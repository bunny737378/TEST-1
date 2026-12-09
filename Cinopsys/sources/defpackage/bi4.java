package defpackage;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashSet;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class bi4 {
    public boolean a;
    public final Object b;
    public Object c;
    public final Object d;
    public Serializable e;
    public final Object f;
    public Object g;
    public final Object h;

    public bi4(g9a g9aVar, cc ccVar) {
        String str;
        String str2 = System.getenv("GOOGLE_API_USE_MTLS_ENDPOINT");
        str2 = str2 == null ? "auto" : str2;
        if ("always".equals(str2)) {
            str = "https://www.mtls.googleapis.com/";
        } else {
            "auto".equals(str2);
            str = "https://www.googleapis.com/";
        }
        vjk vjkVar = new vjk();
        vjkVar.q = new HashSet();
        vjkVar.q = Collections.EMPTY_SET;
        ztk ztkVar = new ztk(vjkVar);
        Pattern patternCompile = Pattern.compile("https://([a-zA-Z]*)(\\.mtls)?\\.googleapis.com/?");
        this.b = g9aVar;
        this.d = ztkVar;
        Logger logger = u1.f;
        this.e = !str.endsWith("/") ? str.concat("/") : str;
        this.f = u1.a("drive/v3/");
        this.c = ccVar;
        Matcher matcher = patternCompile.matcher(str);
        boolean zMatches = matcher.matches();
        this.a = !zMatches;
        this.h = zMatches ? matcher.group(1) : null;
    }

    public static int b(int[] iArr) {
        int i = Integer.MAX_VALUE;
        for (int i2 : iArr) {
            if (i2 <= 0) {
                return 0;
            }
            if (i > i2) {
                i = i2;
            }
        }
        if (i == Integer.MAX_VALUE) {
            return 0;
        }
        return i;
    }

    public static int c(int[] iArr, int[] iArr2) {
        int iB = b(iArr);
        int length = iArr2.length;
        int iMin = Integer.MAX_VALUE;
        for (int i = 0; i < length; i++) {
            if (iArr[i] == iB) {
                iMin = Math.min(iMin, iArr2[i]);
            }
        }
        if (iMin == Integer.MAX_VALUE) {
            return 0;
        }
        return iMin;
    }

    public final gi4 a() {
        return new gi4(this);
    }

    public final void d() {
        this.g = "Cinopsys";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bi4(int[] iArr, int[] iArr2, eb1 eb1Var) {
        this.b = eb1Var;
        this.c = iArr;
        this.d = new c4b(b(iArr));
        this.e = iArr2;
        this.f = new c4b(c(iArr, iArr2));
        Integer numZ0 = ze0.Z0(iArr);
        this.h = new qm7(numZ0 != null ? numZ0.intValue() : 0, 90, 200);
    }
}
