import mpi.*;

public class ArraySumMPI {

    public static void main(String[] args) throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int N = 8;

        int[] array = {10, 20, 30, 40, 50, 60, 70, 80};

        int elementsPerProcess = N / size;

        int[] subArray = new int[elementsPerProcess];

        // Root process distributes data
        if (rank == 0) {

            System.out.println("Original Array:");

            for (int i = 0; i < N; i++) {
                System.out.print(array[i] + " ");
            }

            System.out.println("\n");

            // Send chunks to other processors
            for (int i = 1; i < size; i++) {

                int[] temp = new int[elementsPerProcess];

                for (int j = 0; j < elementsPerProcess; j++) {
                    temp[j] = array[i * elementsPerProcess + j];
                }

                MPI.COMM_WORLD.Send(temp, 0, elementsPerProcess, MPI.INT, i, 0);
            }

            // Root keeps first chunk
            for (int j = 0; j < elementsPerProcess; j++) {
                subArray[j] = array[j];
            }

        } else {

            // Receive data from root
            MPI.COMM_WORLD.Recv(subArray, 0, elementsPerProcess, MPI.INT, 0, 0);
        }

        // Calculate local sum
        int localSum = 0;

        System.out.print("Processor " + rank + " received elements: ");

        for (int i = 0; i < elementsPerProcess; i++) {

            System.out.print(subArray[i] + " ");

            localSum += subArray[i];
        }

        System.out.println("\nProcessor " + rank + " local sum = " + localSum);

        // Send local sum to root
        if (rank != 0) {

            int[] sendSum = {localSum};

            MPI.COMM_WORLD.Send(sendSum, 0, 1, MPI.INT, 0, 1);

        } else {

            int totalSum = localSum;

            System.out.println("\nIntermediate sums:");

            System.out.println("Processor 0 sum = " + localSum);

            for (int i = 1; i < size; i++) {

                int[] recvSum = new int[1];

                MPI.COMM_WORLD.Recv(recvSum, 0, 1, MPI.INT, i, 1);

                System.out.println("Processor " + i + " sum = " + recvSum[0]);

                totalSum += recvSum[0];
            }

            System.out.println("\nFinal Sum = " + totalSum);
        }

        MPI.Finalize();
    }
}