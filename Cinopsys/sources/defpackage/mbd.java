package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class mbd {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    public static Typeface a(Context context, int i, TypedValue typedValue, int i2, u80 u80Var, boolean z) throws Throwable {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i3 = typedValue.assetCookie;
            ch8 ch8Var = gki.b;
            Typeface typeface = (Typeface) ch8Var.c(gki.b(resources, i, string, i3, i2));
            if (typeface != null) {
                if (u80Var != null) {
                    u80Var.b(typeface);
                }
                typefaceA = typeface;
            } else {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        vn5 vn5VarR = dr4.R(resources.getXml(i), resources);
                        if (vn5VarR == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (u80Var != null) {
                                u80Var.a(-3);
                            }
                        } else {
                            typefaceA = gki.a(context, vn5VarR, resources, i, string, typedValue.assetCookie, i2, u80Var, z);
                        }
                    } else {
                        int i4 = typedValue.assetCookie;
                        Typeface typefaceA2 = gki.a.A(context, resources, i, string, i2);
                        if (typefaceA2 != null) {
                            ch8Var.d(gki.b(resources, i, string, i4, i2), typefaceA2);
                        }
                        if (u80Var != null) {
                            if (typefaceA2 != null) {
                                u80Var.b(typefaceA2);
                            } else {
                                u80Var.a(-3);
                            }
                        }
                        typefaceA = typefaceA2;
                    }
                } catch (IOException e) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e);
                    if (u80Var != null) {
                        u80Var.a(-3);
                    }
                } catch (XmlPullParserException e2) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e2);
                    if (u80Var != null) {
                        u80Var.a(-3);
                    }
                }
            }
        } else if (u80Var != null) {
            u80Var.a(-3);
        }
        if (typefaceA != null || u80Var != null) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }
}
