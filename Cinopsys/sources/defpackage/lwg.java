package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class lwg {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final byte f;
    public final byte g;

    /* JADX WARN: Multi-variable type inference failed */
    public lwg(String str, String str2, boolean z, int i, String str3, int i2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = i2;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.g = xcg.K0(upperCase, "INT", false) ? (byte) 3 : (xcg.K0(upperCase, "CHAR", false) || xcg.K0(upperCase, "CLOB", false) || xcg.K0(upperCase, "TEXT", false)) ? (byte) 2 : xcg.K0(upperCase, "BLOB", false) ? (byte) 5 : (xcg.K0(upperCase, "REAL", false) || xcg.K0(upperCase, "FLOA", false) || xcg.K0(upperCase, "DOUB", false)) ? (byte) 4 : (byte) 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof lwg) {
                boolean z = this.d > 0;
                lwg lwgVar = (lwg) obj;
                byte b = lwgVar.f;
                if (z == (lwgVar.d > 0) && e77.i(this.a, lwgVar.a) && this.c == lwgVar.c) {
                    String str = lwgVar.e;
                    byte b2 = this.f;
                    String str2 = this.e;
                    if ((b2 != 1 || b != 2 || str2 == null || z6e.O(str2, str)) && ((b2 != 2 || b != 1 || str == null || z6e.O(str, str2)) && ((b2 == 0 || b2 != b || (str2 == null ? str == null : z6e.O(str2, str))) && this.g == lwgVar.g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
    }

    public final String toString() {
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        StringBuilder sbT = tb2.t("\n                |Column {\n                |   name = '", this.a, "',\n                |   type = '", this.b, "',\n                |   affinity = '");
        bvc.y(sbT, this.g, "',\n                |   notNull = '", this.c, "',\n                |   primaryKeyPosition = '");
        sbT.append(this.d);
        sbT.append("',\n                |   defaultValue = '");
        sbT.append(str);
        sbT.append("'\n                |}\n            ");
        return ycg.l0(ycg.n0(sbT.toString()), "    ");
    }
}
