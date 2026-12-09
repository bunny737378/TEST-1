package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class ral {
    public final Context a;
    public final vfg b;

    public ral(Context context, vfg vfgVar) {
        this.a = context;
        this.b = vfgVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ral)) {
            return false;
        }
        ral ralVar = (ral) obj;
        if (!this.a.equals(ralVar.a)) {
            return false;
        }
        vfg vfgVar = ralVar.b;
        vfg vfgVar2 = this.b;
        if (vfgVar2 == null) {
            return vfgVar == null;
        }
        return vfgVar2.equals(vfgVar);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        vfg vfgVar = this.b;
        return (iHashCode * 1000003) ^ (vfgVar == null ? 0 : vfgVar.hashCode());
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.b);
        StringBuilder sb = new StringBuilder(length + 45 + strValueOf.length() + 1);
        tb2.A(sb, "FlagsContext{context=", string, ", hermeticFileOverrides=", strValueOf);
        sb.append('}');
        return sb.toString();
    }
}
