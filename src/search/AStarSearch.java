class AStarSearch {

    // Perform A* search
    Board solve(Board initialBoard) {
        PriorityQueue<Node> openSet
        Set<Node> closedSet

        Node start = new Node(initialBoard, g=0, h=Heuristic.attackingPairs(initialBoard))
        openSet.add(start)

        while (!openSet.isEmpty()) {
            Node current = openSet.poll()
            if (current.board.isGoalState())
                return current.board

            closedSet.add(current)

            for each neighbor in current.board.neighbors() {
                int g = current.g + 1
                int h = Heuristic.attackingPairs(neighbor)
                Node neighborNode = new Node(neighbor, g, h)
                if neighborNode not in closedSet
                    openSet.add(neighborNode)
            }
        }
        return null
    }
}


