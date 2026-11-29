DrinkLibrary.jar: src/*.java lib/gson.jar
	mkdir -p out
	javac -cp lib/gson.jar -d out src/*.java
	cd out && jar xf ../lib/gson.jar com
	jar cfe DrinkLibrary.jar Main -C out .

run: DrinkLibrary.jar
	java -jar DrinkLibrary.jar

clean:
	rm -rf out DrinkLibrary.jar
