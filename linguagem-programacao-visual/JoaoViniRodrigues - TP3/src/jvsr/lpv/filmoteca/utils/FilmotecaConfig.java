package jvsr.lpv.filmoteca.utils;

import javax.swing.UIManager;

public class FilmotecaConfig {
	//Escolhe o Look and feel para Nimbus
		public static final String LOOK_AND_FEEL = UIManager.getInstalledLookAndFeels()[1].getClassName();

		//Dados Sobre
		public static final String NOME_PROGRAMA = "Filmoteca",
				VERSAO = "0.1",
				AUTORIA = "João Vinicius Da Silva Rodrigues",
				TURMA = "Técnico em Informática - 4º Período",
				COPYRIGHT = "Copyright (c) 2022 IF Sudeste MG - Campus Barbacena";
		
}
