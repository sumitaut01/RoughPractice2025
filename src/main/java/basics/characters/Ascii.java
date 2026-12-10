package basics.characters;

import org.testng.annotations.Test;

/**
 * ASCII/Unicode exploration: cast each int 0..255 to char and print the alphabetic ones
 * (65-90 A-Z, 97-122 a-z, plus accented letters), which shows how char and int are
 * interchangeable. The two @Test methods (Test, TestX) are identical duplicates.
 *
 * <p>NOTE: {@code Character.isDigit(int)} takes a codepoint, so {@code isDigit(0..4)}
 * checks control characters, not the digits '0'..'4' - use {@code isDigit('0'+i)}.
 */
public class Ascii {

    public static void main(String[] args) {

        for (int i = 0; i < 256; i++) {
            char ch = (char) i;
            if (Character.isAlphabetic(ch)) {
                System.out.println(i + " " + ch);
            }
        }
    }
    //65 A
    //66 B
    //67 C
    //68 D
    //69 E
    //70 F
    //71 G
    //72 H
    //73 I
    //74 J
    //75 K
    //76 L
    //77 M
    //78 N
    //79 O
    //80 P
    //81 Q
    //82 R
    //83 S
    //84 T
    //85 U
    //86 V
    //87 W
    //88 X
    //89 Y
    //90 Z
    //97 a
    //98 b
    //99 c
    //100 d
    //101 e
    //102 f
    //103 g
    //104 h
    //105 i
    //106 j
    //107 k
    //108 l
    //109 m
    //110 n
    //111 o
    //112 p
    //113 q
    //114 r
    //115 s
    //116 t
    //117 u
    //118 v
    //119 w
    //120 x
    //121 y
    //122 z
    //170 ª
    //181 µ
    //186 º
    //192 À
    //193 Á
    //194 Â
    //195 Ã
    //196 Ä
    //197 Å
    //198 Æ
    //199 Ç
    //200 È
    //201 É
    //202 Ê
    //203 Ë
    //204 Ì
    //205 Í
    //206 Î
    //207 Ï
    //208 Ð
    //209 Ñ
    //210 Ò
    //211 Ó
    //212 Ô
    //213 Õ
    //214 Ö
    //216 Ø
    //217 Ù
    //218 Ú
    //219 Û
    //220 Ü
    //221 Ý
    //222 Þ
    //223 ß
    //224 à
    //225 á
    //226 â
    //227 ã
    //228 ä
    //229 å
    //230 æ
    //231 ç
    //232 è
    //233 é
    //234 ê
    //235 ë
    //236 ì
    //237 í
    //238 î
    //239 ï
    //240 ð
    //241 ñ
    //242 ò
    //243 ó
    //244 ô
    //245 õ
    //246 ö
    //248 ø
    //249 ù
    //250 ú
    //251 û
    //252 ü
    //253 ý
    //254 þ
    //255 ÿ

    @Test
    public void Test() {
        for(int i=0;i<5;i++){

            System.out.println(i);
            System.out.println((char)i);
            System.out.println(Character.isDigit(i));

        }
    }

    @Test
    public void TestX() {
        for(int i=0;i<5;i++){

            System.out.println(i);
            System.out.println((char)i);
            System.out.println(Character.isDigit(i));

        }
    }

}
