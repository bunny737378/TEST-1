package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vid implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ vid(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        switch (this.q) {
            case 0:
                String strM = xe8.m(7);
                cvg cvgVar = zid.a;
                return new sjb(strM);
            case 1:
                String strR = xe8.r(3);
                cvg cvgVar2 = zid.a;
                return new sjb(strR);
            case 2:
                String strR2 = xe8.r(1);
                cvg cvgVar3 = zid.a;
                return new sjb(strR2);
            case 3:
                String strS = xe8.s(true);
                cvg cvgVar4 = zid.a;
                return new sjb(strS);
            case 4:
                String strO = xe8.o(true);
                cvg cvgVar5 = zid.a;
                return new sjb(strO);
            case 5:
                String strM2 = xe8.m(6);
                cvg cvgVar6 = zid.a;
                return new sjb(strM2);
            case 6:
                String strM3 = xe8.m(5);
                cvg cvgVar7 = zid.a;
                return new sjb(strM3);
            case 7:
                String strM4 = xe8.m(4);
                cvg cvgVar8 = zid.a;
                return new sjb(strM4);
            case 8:
                String strC = xe8.c(false, false);
                cvg cvgVar9 = zid.a;
                return new sjb(strC);
            case 9:
                String strR3 = xe8.r(7);
                cvg cvgVar10 = zid.a;
                return new sjb(strR3);
            case 10:
                String strC2 = xe8.c(true, true);
                cvg cvgVar11 = zid.a;
                return new sjb(strC2);
            case 11:
                String strC3 = xe8.c(false, true);
                cvg cvgVar12 = zid.a;
                return new sjb(strC3);
            case 12:
                String strQ = xe8.q(3);
                cvg cvgVar13 = zid.a;
                return new sjb(strQ);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                String strQ2 = xe8.q(2);
                cvg cvgVar14 = zid.a;
                return new sjb(strQ2);
            case 14:
                String strR4 = xe8.r(5);
                cvg cvgVar15 = zid.a;
                return new sjb(strR4);
            case 15:
                String strR5 = xe8.r(6);
                cvg cvgVar16 = zid.a;
                return new sjb(strR5);
            case 16:
                String strR6 = xe8.r(4);
                cvg cvgVar17 = zid.a;
                return new sjb(strR6);
            case 17:
                String strO2 = xe8.o(false);
                cvg cvgVar18 = zid.a;
                return new sjb(strO2);
            case 18:
                cvg cvgVar19 = zid.a;
                return new sjb("\n    uniform shader content;\n    uniform float2 interactionPosition;\n    uniform float interactionRadius;\n    uniform float featherWidth;\n\n    vec4 main(vec2 coord) {\n      vec4 color = content.eval(coord);\n      if (color.a <= 0.0001) return vec4(0.0);\n\n      float distanceToEdge = interactionRadius - distance(coord, interactionPosition);\n      float mask = smoothstep(0.0, max(featherWidth, 0.0001), distanceToEdge);\n      return vec4((color.rgb / color.a) * mask, mask);\n    }\n  ");
            case 19:
                String strS2 = xe8.s(false);
                cvg cvgVar20 = zid.a;
                return new sjb(strS2);
            case 20:
                String strM5 = xe8.m(3);
                cvg cvgVar21 = zid.a;
                return new sjb(strM5);
            case 21:
                String strM6 = xe8.m(1);
                cvg cvgVar22 = zid.a;
                return new sjb(strM6);
            case 22:
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                return new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
            case 23:
                return new ekd(new LinkedHashMap());
            case 24:
                return null;
            case 25:
                sm1[] sm1VarArrValues = sm1.values();
                sm1VarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.ui.navigation.BottomTab", (Enum[]) sm1VarArrValues);
            case 26:
                return new HashSet();
            case 27:
                return new lqd(0);
            case 28:
                return null;
            default:
                try {
                    return i53.P(d9e.Z(d9e.O(Arrays.asList(new qna()).iterator())));
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(th.getMessage(), th);
                }
        }
    }
}
