package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class uvi {
    public static final ick a;

    static {
        ick oviVar;
        if (sr.a()) {
            oviVar = new jvi();
        } else {
            oviVar = ovi.O0() ? new ovi() : new mvi();
        }
        a = oviVar;
    }

    public static int a(int i, String str) throws rvi {
        int length = str.length();
        int i2 = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 2048) {
                i2 += (127 - cCharAt) >>> 31;
            } else {
                i2 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(str, i) < 65536) {
                        throw new rvi(bjb.i(i, length, "Unpaired surrogate at index ", " of "));
                    }
                    i++;
                }
            }
            i++;
        }
        return i2;
    }
}
