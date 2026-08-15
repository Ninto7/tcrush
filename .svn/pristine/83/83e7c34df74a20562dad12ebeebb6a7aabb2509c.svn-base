package jpp.tcrush.parse;
import jpp.tcrush.gamelogic.Shape;
import jpp.tcrush.parse.ParserUtils.*;

import jpp.tcrush.gamelogic.Level;
import jpp.tcrush.gamelogic.field.GameFieldElement;
import jpp.tcrush.gamelogic.utils.Coordinate2D;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class LevelParser {
    public static Level parseStreamToLevel(InputStream inputStream){
        try(BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))){
            String firstLine = reader.readLine();
            if (firstLine == null || !firstLine.equals("TCrush-LevelDefinition:")) {
                throw new InputMismatchException("Header fehlt oder falsch.");
            }
            List<String> field= new ArrayList<>();
            String line;
            while ((line= reader.readLine())!=null && !line.trim().isEmpty()){
                field.add(line);
            }
            if(field.isEmpty()) throw new InputMismatchException();
            String s="";
            for(String string:field){
                s= s+string.trim()+"\n";
            }
            Map<Coordinate2D, GameFieldElement> fieldMap = ParserUtils.parseStringToFieldMap(s);
            String shapesHeader = reader.readLine();
            if (shapesHeader == null || !shapesHeader.equals("Shapes:")) {
                throw new InputMismatchException("'Shapes:'-Abschnitt fehlt.");
            }
            List<Shape> shapes=new ArrayList<>();
            while((line = reader.readLine())!=null){
                if (line.trim().isEmpty())continue;
                shapes.add(ParserUtils.parseStringToShape(line));
            }
            try {
                return new Level(fieldMap, shapes);
            }catch (IllegalArgumentException e){
                throw new InputMismatchException("Ungültiges Level: " + e.getMessage());
            }



        }catch (IOException e){
            throw new InputMismatchException();
        }
    }
    public static void writeLevelToStream(Level level, OutputStream outputStream){
        try {
            String data = level.toString();
            byte[] bytes = data.getBytes(StandardCharsets.UTF_8);
            outputStream.write(bytes);
            outputStream.flush();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
