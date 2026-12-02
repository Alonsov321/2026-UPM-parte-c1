package es.upm.grise.file;

import java.util.ArrayList;

public class File {

	private ArrayList<Character> content;
	private FileType type;
	private Location location;

	/*
	 * Constructor
	 */

	public File(FileType type, Location location) {}

	/*
	 * Method to code/test
	 */

	public void addProperty(char[] content) {}

	/*
	 * Method to code/test
	 */

	public void addImageBytes(char[] content) {}

	/*
	 * Method to code/test
	 */

	public long getCRC32() {
		return 0;
	}

	/*
	 * Others getters and setters
	 */

	public ArrayList<Character> getContent() {
		return content;
	}

	public FileType getType() {
		return type;
	}

	public Location getLocation() {
		return location;
	}

}
