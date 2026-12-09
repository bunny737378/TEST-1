package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class fal {
    public final String a;
    public final boolean b;

    public fal(String str, boolean z) {
        ual.m(str);
        this.a = str;
        ual.m("com.google.android.gms");
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fal)) {
            return false;
        }
        fal falVar = (fal) obj;
        return dtk.i(this.a, falVar.a) && dtk.i("com.google.android.gms", "com.google.android.gms") && dtk.i(null, null) && this.b == falVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, "com.google.android.gms", null, 4225, Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        ual.p(null);
        throw null;
    }
}
