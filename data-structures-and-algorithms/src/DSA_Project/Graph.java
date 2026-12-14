package DSA_Project;

public class Graph {
    private int[][] matrix;
    private String[] vertexIDs; // Now stores Strings (IDs) instead of Course objects
    private int numVertices;

    public Graph() {
        matrix = new int[0][0];
        vertexIDs = new String[0];
        numVertices = 0;
    }

    public void buildGraph(DLL plan) {
        // --- STEP 1: Gather EVERY unique Course ID (from plan AND prerequisites) ---
        DLL uniqueIDs = new DLL();
        node current = plan.getHead();

        while (current != null) {
            CourseNode cn = (CourseNode) current;
            String mainID = cn.getCourse().getCourseID();

            // Add the main course ID if we haven't seen it yet
            if (!containsString(uniqueIDs, mainID)) {
                uniqueIDs.addLast(new StringNode(mainID));
            }

            // Check its prerequisites and add those IDs if we haven't seen them yet
            node preReqNode = cn.getCourse().getPreRequists().getHead();
            while (preReqNode != null) {
                StringNode sn = (StringNode) preReqNode;
                String preID = sn.getS();

                if (!containsString(uniqueIDs, preID)) {
                    uniqueIDs.addLast(new StringNode(preID));
                }
                preReqNode = preReqNode.getNext();
            }
            current = current.getNext();
        }

        // --- STEP 2: Count the total unique vertices ---
        numVertices = 0;
        node countNode = uniqueIDs.getHead();
        while (countNode != null) {
            numVertices++;
            countNode = countNode.getNext();
        }

        if (numVertices == 0) {
            return; // Nothing to build
        }

        // --- STEP 3: Initialize Arrays ---
        matrix = new int[numVertices][numVertices];
        vertexIDs = new String[numVertices];

        // --- STEP 4: Populate the vertex mapping array ---
        int index = 0;
        node idNode = uniqueIDs.getHead();
        while (idNode != null) {
            StringNode sn = (StringNode) idNode;
            vertexIDs[index] = sn.getS();
            index++;
            idNode = idNode.getNext();
        }

        // --- STEP 5: Draw the Edges in the 2D Matrix ---
        current = plan.getHead();
        while (current != null) {
            CourseNode cn = (CourseNode) current;
            String targetID = cn.getCourse().getCourseID();
            int targetIndex = getIndexByID(targetID); // The course that requires the prerequisite

            node preReqNode = cn.getCourse().getPreRequists().getHead();
            while (preReqNode != null) {
                StringNode sn = (StringNode) preReqNode;
                String sourceID = sn.getS();
                int sourceIndex = getIndexByID(sourceID); // The prerequisite course itself

                // Draw the directed edge: Source -> Target
                if (sourceIndex != -1 && targetIndex != -1) {
                    matrix[sourceIndex][targetIndex] = 1;
                }
                preReqNode = preReqNode.getNext();
            }
            current = current.getNext();
        }
    }

    // Custom helper method to check if an ID is already in our temporary DLL
    private boolean containsString(DLL list, String searchID) {
        node current = list.getHead();
        while (current != null) {
            StringNode sn = (StringNode) current;
            if (sn.getS().equals(searchID)) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    // Helper method to translate a Course ID string into its matrix index
    private int getIndexByID(String id) {
        for (int i = 0; i < numVertices; i++) {
            if (vertexIDs[i].equals(id)) {
                return i;
            }
        }
        return -1;
    }

    // Displays what future courses become available
    public void showUnlockedCourses(String courseID) {
        int sourceIndex = getIndexByID(courseID);

        if (sourceIndex == -1) {
            System.out.println("Course ID " + courseID + " is not in the system or listed as a prerequisite.");
            return;
        }

        System.out.println("\n--- Courses Unlocked by completing Course ID: " + courseID + " ---");
        boolean unlocksAnything = false;

        // Scan the matrix row for the provided course ID
        for (int j = 0; j < numVertices; j++) {
            if (matrix[sourceIndex][j] == 1) {
                System.out.println("- Unlocks Course ID: " + vertexIDs[j]);
                unlocksAnything = true;
            }
        }

        if (!unlocksAnything) {
            System.out.println("This course currently does not unlock any future courses in your plan.");
        }
    }
}