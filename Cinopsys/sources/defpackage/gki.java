package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class gki {
    public static final s06 a;
    public static final ch8 b;
    public static Paint c;

    static {
        Trace.beginSection("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            a = new nki();
        } else if (i >= 29) {
            a = new mki();
        } else if (i >= 28) {
            a = new lki();
        } else if (i >= 26) {
            a = new kki();
        } else if (iki.C0()) {
            a = new iki();
        } else {
            a = new hki();
        }
        b = new ch8(16);
        c = null;
        Trace.endSection();
    }

    public static Typeface a(Context context, vn5 vn5Var, Resources resources, int i, String str, int i2, int i3, u80 u80Var, boolean z) {
        Typeface typefaceX;
        Typeface typefaceBuild;
        FontFamily fontFamilyBuild;
        boolean z2 = vn5Var instanceof yn5;
        ch8 ch8Var = b;
        if (z2) {
            yn5 yn5Var = (yn5) vn5Var;
            String strC = yn5Var.c();
            if (TextUtils.isEmpty(strC) || (typefaceBuild = c(strC)) == null) {
                ArrayList arrayList = (ArrayList) yn5Var.b();
                if (arrayList.size() != 1) {
                    if (Build.VERSION.SDK_INT < 31) {
                        typefaceBuild = null;
                        break;
                    }
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList.size()) {
                            Typeface.CustomFallbackBuilder customFallbackBuilderC = null;
                            int i5 = 0;
                            while (true) {
                                if (i5 < arrayList.size()) {
                                    on5 on5Var = (on5) arrayList.get(i5);
                                    if (i5 == arrayList.size() - 1 && TextUtils.isEmpty(on5Var.f)) {
                                        customFallbackBuilderC.setSystemFallback(on5Var.e);
                                    } else {
                                        String str2 = on5Var.e;
                                        String str3 = on5Var.f;
                                        Font fontD = d(c(str2));
                                        if (fontD == null) {
                                            Log.w("TypefaceCompat", "Unable identify the primary font for " + on5Var.e + ". Falling back to provider font.");
                                        } else {
                                            if (TextUtils.isEmpty(str3)) {
                                                fontFamilyBuild = a56.g(fontD).build();
                                            } else {
                                                try {
                                                    a56.f();
                                                    a56.h();
                                                    fontFamilyBuild = a56.d(xt.a(fontD).setFontVariationSettings(str3).build()).build();
                                                } catch (IOException unused) {
                                                    Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                                }
                                            }
                                            if (customFallbackBuilderC == null) {
                                                customFallbackBuilderC = a56.c(fontFamilyBuild);
                                            } else {
                                                customFallbackBuilderC.addCustomFallback(fontFamilyBuild);
                                            }
                                            i5++;
                                        }
                                    }
                                }
                                typefaceBuild = customFallbackBuilderC.build();
                                break;
                            }
                        }
                        if (c(((on5) arrayList.get(i4)).e) != null) {
                            i4++;
                        }
                        typefaceBuild = null;
                        break;
                    }
                }
                typefaceBuild = c(((on5) arrayList.get(0)).e);
            }
            if (typefaceBuild != null) {
                if (u80Var != null) {
                    u80Var.b(typefaceBuild);
                }
                ch8Var.d(b(resources, i, str, i2, i3), typefaceBuild);
                return typefaceBuild;
            }
            boolean z3 = !z ? u80Var != null : yn5Var.a() != 0;
            int iD = z ? yn5Var.d() : -1;
            Handler handlerD = u80.d();
            z8a z8aVar = new z8a(u80Var, (byte) 11);
            List listB = yn5Var.b();
            oj8 oj8Var = new oj8(z8aVar, dbb.w(handlerD), (byte) 6);
            if (z3) {
                ArrayList arrayList2 = (ArrayList) listB;
                if (arrayList2.size() > 1) {
                    ds.i("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                typefaceX = un5.d(context, (on5) arrayList2.get(0), oj8Var, i3, iD);
            } else {
                typefaceX = un5.c(context, listB, i3, oj8Var);
            }
        } else {
            typefaceX = a.x(context, (wn5) vn5Var, resources, i3);
            if (u80Var != null) {
                if (typefaceX != null) {
                    u80Var.b(typefaceX);
                } else {
                    u80Var.a(-3);
                }
            }
        }
        if (typefaceX != null) {
            ch8Var.d(b(resources, i, str, i2, i3), typefaceX);
        }
        return typefaceX;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    public static Font d(Typeface typeface) {
        Paint paint = c;
        if (paint == null) {
            paint = new Paint();
            c = paint;
        }
        paint.setTextSize(10.0f);
        c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
