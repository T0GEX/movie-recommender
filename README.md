How to compile and run this program:

Step 1. Download/Clone the Repository <br>
Clone the repository or download the project files to your local machine. <br>
<br>
Step 2. Navigate to the Project <br>
Navigate to the src folder where all the Java files are located (Can be done through a terminal/command prompt). <br>
<br>
Step 3. Compile the Java Program <br>
To compile the Java code, run the following command in your terminal: <br>
&ensp; javac Filename.java <br>
<br>
Since the project consists of multiple Java files, you can compile all of them at once by using: <br>
&ensp; javac *.java <br>
  <br>
Step 4. Run the Java Program <br>
After the program is compiled, run it using the following command: <br>
&ensp; java Filename <br>

---

Required Java version:
openjdk version "21.0.8" 2025-07-15

---

Purpose of each directory:
- /milestone1: contains directories related to milestone1
- /milestone1/src: contains all Java source code files
- /milestone1/docs: contains our documents (Software Requirements Specification, Software Design Document)
- /milestone1/data: contains movies.txt and my_ratings.txt
- /milestone2: contains directories related to milestone2
- /milestone2/src: contains all Java source code files
- /milestone2/docs: contains our documents (Product backlog, Sprint backlog, and bug documentation)
- /milestone2/data: contains movies.txt and my_ratings.txt
- /milestone2/testing: contains test code files and our testing log document

How the data files should be structured:
- movies.txt: each line contains the data of one movie (except the first line). The data has the following order: movie_id,title,director,year,genres,avg_rating,num_ratings. This is also shown in the first line of the file.
- my_ratings.txt: each line contains the data of one user rated movie (except the first line). The data has the following order: movie_id,rating,timestamp. This is also shown in the first line of the file.
