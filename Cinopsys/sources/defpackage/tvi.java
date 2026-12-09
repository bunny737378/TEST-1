package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class tvi {
    public static final bki a;

    static {
        bki nviVar;
        if (rr.a()) {
            nviVar = new ivi();
        } else {
            nviVar = nvi.i0() ? new nvi() : new lvi();
        }
        a = nviVar;
    }

    public static int a(int i, String str) throws qvi {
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
                        throw new qvi(bjb.i(i, length, "Unpaired surrogate at index ", " of "));
                    }
                    i++;
                }
            }
            i++;
        }
        return i2;
    }
}
