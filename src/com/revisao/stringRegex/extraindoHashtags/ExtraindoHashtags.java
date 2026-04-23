package com.revisao.stringRegex.extraindoHashtags;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExtraindoHashtags {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o texto:");
        String texto = scanner.nextLine();

        Pattern pattern = Pattern.compile("#\\w+");
        Matcher matcher = pattern.matcher(texto);

//        boolean encontrou = false;
//
//        while (matcher.find()){
//            System.out.println("Hashtags encontradas: " +matcher.group());
//            encontrou = true;
//        } if (!encontrou){
//            System.out.println("Nenhuma hashtag encontrada.");
//        }

        ArrayList<String> hashtag = new ArrayList<>();

        while (matcher.find()){
            hashtag.add(matcher.group());
        }

        if (hashtag.isEmpty()){
            System.out.println("Nenhuma hashtag encontrada.");
        } else {
            System.out.println("Hashtags encontradas: " +String.join(",",hashtag));
        }

    }
}
