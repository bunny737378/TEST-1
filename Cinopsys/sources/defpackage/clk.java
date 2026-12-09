package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Formattable;

/* JADX INFO: loaded from: classes.dex */
public final class clk {
    public final zlk a;
    public int b = 0;
    public int c = -1;
    public final Object[] d;
    public final StringBuilder e;
    public int f;

    public clk(zlk zlkVar, Object[] objArr, StringBuilder sb) {
        jn4.j0("context", zlkVar);
        this.a = zlkVar;
        this.f = 0;
        this.d = objArr;
        this.e = sb;
    }

    public static void b(StringBuilder sb, Object obj, String str) {
        sb.append("[INVALID: format=");
        sb.append(str);
        sb.append(", type=");
        sb.append(obj.getClass().getCanonicalName());
        sb.append(", value=");
        sb.append(ilk.a(obj));
        sb.append(']');
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0041  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b1  */
    public final void a(Object obj, flk flkVar, glk glkVar) {
        boolean zIsValidCodePoint;
        int iE = lra.E(flkVar.c());
        StringBuilder sb = this.e;
        if (iE != 0) {
            if (iE != 1) {
                zIsValidCodePoint = false;
                if (iE != 2) {
                    if (iE != 3) {
                        if (iE != 4) {
                            throw null;
                        }
                        if ((obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal)) {
                            zIsValidCodePoint = true;
                        }
                    } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof BigInteger)) {
                        zIsValidCodePoint = true;
                    }
                } else if (obj instanceof Character) {
                    zIsValidCodePoint = true;
                } else if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                    zIsValidCodePoint = Character.isValidCodePoint(((Number) obj).intValue());
                }
            } else {
                zIsValidCodePoint = obj instanceof Boolean;
            }
            if (!zIsValidCodePoint) {
                b(sb, obj, flkVar.d());
                return;
            }
        }
        int iOrdinal = flkVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (glkVar.c()) {
                    sb.append(obj);
                    return;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal == 5 && glkVar.b().equals(glkVar)) {
                        ilk.c(sb, (Number) obj, glkVar);
                        return;
                    }
                } else if (glkVar.c()) {
                    sb.append(obj);
                    return;
                }
            } else if (glkVar.c()) {
                if (obj instanceof Character) {
                    sb.append(obj);
                    return;
                }
                int iIntValue = ((Number) obj).intValue();
                if ((iIntValue >>> 16) == 0) {
                    sb.append((char) iIntValue);
                    return;
                } else {
                    sb.append(Character.toChars(iIntValue));
                    return;
                }
            }
        } else if (obj instanceof Formattable) {
            ilk.b((Formattable) obj, sb, glkVar);
            return;
        } else if (glkVar.c()) {
            sb.append(ilk.a(obj));
            return;
        }
        String strD = flkVar.d();
        if (!glkVar.c()) {
            int iB = flkVar.b();
            if (glkVar.f()) {
                iB &= 65503;
            }
            StringBuilder sb2 = new StringBuilder("%");
            glkVar.g(sb2);
            sb2.append((char) iB);
            strD = sb2.toString();
        }
        sb.append(String.format(ilk.a, strD, obj));
    }
}
