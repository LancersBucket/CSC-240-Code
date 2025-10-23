In this project I created a program to read the Red Record by Ida B. Wells, and process the lynching records from 1892-1894. Firstly, I created a rough plan listing my requirements and using UML diagrams to visualize how I wanted to start my code. Although I didn't closely stick to my plan, I found it helpful to start working on the program to be able to see exactly how I was going to do things, such as extracting the text to process. Extracting the text was the hardest part of the project, and I iterated on several methods to do so, primarily using a series of nested loops, until I eventually settled on using RegEx to pull out the data cleaner. Even after that, I still had to adapt to several edge cases and inconsistences that the data contained, from missing semicolons, to extraneous commas. Eventually, I was able to complete it and moved on to sorting the data to export it as a CSV file, which was far smoother than processing the text file. I believe that the CSV's are mostly accurate, as the data is normalized. If it was not accurate, I would be able to see misshapen data rows (i.e. too short or too long of a row).

After this project, I feel that I have a better understanding overall of text processing, better being able to extract it while using more advanced methods such as RegEx. 
```JAVA
// TextProcessor.java lines 52-56
String rex = "\\n[A-Z]+\\n";
Matcher m = Pattern.compile(rex).matcher(data.toString());
m.find();
String firstEntry = m.group().trim();
String[] npentries = (...data.toString().split(rex,2)[1].trim())...;
```

I also better understand using classes, and the purpose behind separating your code, as it ultimately creates a more modular system. 
```JAVA
// RedRecordProcessor.java lines 4-8
// Creating a general TextProcessor class to handle summaries and regular entries
TextProcessor y1892States = new TextProcessor("RedRecordIdaBWells.txt", "the following states:", "Of this number 160 were of Negro descent. Four of them were lynched in New");
// Creating a summary of just the state information and returning a custom DataSet
DataSet extracted1892States = y1892States.processSummary("State");
// Using the DataSet sort method
extracted1892States.sort("State");
// Creating a CSV class with a name and the DataSet
CSV out = new CSV("1892_States", extracted1892States);
// Using the CSV class to output the file
out.writeFile();
```

While I had an understanding of how to read and write files in Python, this project allowed me to translate that understanding into Java, along with learning the syntax and pitfalls of reading and writing a file, with exceptions and error handling.
```JAVA
// TextProcessor.java lines 22-49
// Using an advanced method to read in only the portion of the file I need to, based on a start and end token

StringBuilder data = new StringBuilder();
try {
	File myObj = new File(filename);
	Scanner myReader = new Scanner(myObj);
	boolean read = false;
	while (myReader.hasNextLine()) {
		String line = myReader.nextLine();
		
		// Stop reading if it sees the end line
		if (line.equals(end)) {
			read = false;
		}
		// Read in the line and appen a newline
		if (read) {
			data.append(line);
			data.append("\n");
		}
		// Start reading if it sees the start line
		if (line.equals(start)) {
			read = true;
		}
	}
	myReader.close();
// Error handling with the FIleNotFoundException
} catch (FileNotFoundException e) {
	System.out.println("An error occurred.");
	e.printStackTrace();
}
```

```JAVA
// CSV 13-22
// Using a FileWriter to output to a file instead of similar syntax in python
// f = open(filename+".csv","a"); f.write(data); f.close()
try {
	FileWriter f = new FileWriter(fileName+".csv");
	f.write(data);
	f.close();
	return true;
} catch (IOException e) {
	System.out.println("An error occurred.");
	e.printStackTrace();
	return false;
}
```
