package lvp.editor.arquivo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

public class TextFile implements AutoCloseable {
	private String nameFile;
	
	private BufferedReader bufferedReader;
	
	private BufferedWriter bufferedWriter;
	
	public TextFile() {
	}
	
	public TextFile(String nameFile) throws FileNotFoundException{
		open(nameFile, StandardCharsets.UTF_8);
	}
	
	public TextFile(String nameFile, Charset charset) throws FileNotFoundException{
		open(nameFile, charset);
	}

	public String getNameFile() {
		return nameFile;
	}
	
	public void open(String nameFile, Charset charset) throws FileNotFoundException {
		this.nameFile = nameFile;
		
		bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(nameFile), charset));
		
	}
	
	public void open(String nameFile) throws FileNotFoundException {
		open(nameFile, StandardCharsets.UTF_8);
	}
	
	public void create(String nameFile, Charset charset) throws FileNotFoundException {
		this.nameFile = nameFile;
		bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(nameFile), charset));
	}
	
	public void create(String nameFile) throws FileNotFoundException {
		create(nameFile, StandardCharsets.UTF_8);
	}
	
	public void write(String string) throws IOException {
		bufferedWriter.write(string);
		bufferedWriter.newLine();
	}
	
	public String read() throws IOException {
		String linha;
		StringBuilder textoStringBuilder = new StringBuilder();
		do {
			linha = bufferedReader.readLine();
			if(linha != null) {
				textoStringBuilder.append(linha);
				textoStringBuilder.append('\n');
			}
		}while (linha != null);
		
		return textoStringBuilder.toString();
	}
	
	public String readLine() throws IOException {
		return bufferedReader.readLine();
	}
	
	public void close() throws IOException {
		if (bufferedReader != null) bufferedReader.close();
		if (bufferedWriter != null) bufferedWriter.close();
	}
}

