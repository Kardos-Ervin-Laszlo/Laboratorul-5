<img width="1600" height="856" alt="Lab 5 " src="https://github.com/user-attachments/assets/ded1188d-5b24-429a-a0ac-c7fc183fe7af" />
# Lab5BouncySquareTextures

## Ce face aplicatia
Afiseaza un patrat 2D cu textura aplicata peste el.
Textura este repetata, distorsionata prin geometria patratului si animata prin modificarea coordonatelor de textura.

## Cerinte implementate
- imagine textura in `res/drawable/hedly.png`
- `createTexture(GL10 gl, Context contextRef, int resource)`
- `BitmapFactory.decodeResource`
- `glGenTextures`
- `glBindTexture`
- `GLUtils.texImage2D`
- `GL_TEXTURE_2D`
- `GL_TEXTURE_COORD_ARRAY`
- `glTexCoordPointer`
- `GL_REPEAT`
- blending cu `glBlendFunc`
- coordonate textura peste 1.0 pentru repetare
- geometrie modificata pentru distorsionarea texturii
- animatie dinamica a coordonatelor texturii
