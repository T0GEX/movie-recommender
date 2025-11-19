How to compile and run this program:

Step 1. Download/Clone the Repository
Clone the repository or download the project files to your local machine.

Step 2. Navigate to the Project
Navigate to the src folder where all the Java files are located (Can be done through a terminal/command prompt).

Step 3. Compile the Java Program
To compile the Java code, run the following command in your terminal:
  javac Filename.java

Since the project consists of multiple Java files, you can compile all of them at once by using:
  javac *.java

Step 4. Run the Java Program
After the program is compiled, run it using the following command:
  java Filename


Required Java version:
openjdk version "21.0.8" 2025-07-15

Purpose of each directory:
- /src: contains all Java source code files
- /docs: contains our documents (Software Requirements Specification, Software Design Document, and testing documents)
- /data: contains movies.txt and my_ratings.txt

How the data files should be structured:
- movies.txt: each line contains the data of one movie. The data has the following order: movie_id,title,director,year,genres,avg_rating,num_ratings
- my_ratings.txt: each line contains the data of one rated movie. The data has the following order: movie_id,rating,timestamp
