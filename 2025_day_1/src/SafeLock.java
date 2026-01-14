public class SafeLock {
    int dialPositions = 50;
    int stoppedAtZeroCounter = 0;
    int passedToZeroCounter = 0;
    final int SIZE = 100;

    int numberOfChanges = 0;

    void makeRotations(String rotations) {
        char rotationDirection = rotations.charAt(0);
        int rotationClicks = Integer.parseInt(rotations.substring(1));

        for (int i = 0; i < rotationClicks; i++) {
            switch (rotationDirection){
                case 'R':
                    dialPositions = (dialPositions + 1) % SIZE;
                    break;
                case 'L':
                    dialPositions = (dialPositions - 1 + SIZE) % SIZE;
                    break;
            }
            if(dialPositions == 0){
                passedToZeroCounter++;
            }
        }

        numberOfChanges++;
        if (dialPositions == 0){
            stoppedAtZeroCounter++;
        }
    }
}
