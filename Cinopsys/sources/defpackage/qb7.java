package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class qb7 {
    public final LinkedHashMap a;

    public qb7(byte b) {
        switch (b) {
            case 1:
                this.a = new LinkedHashMap();
                break;
            default:
                this.a = new LinkedHashMap();
                break;
        }
    }

    public static String b(int i, int i2, String str) {
        return i + '-' + i2 + '-' + str;
    }

    public final pb7 a() {
        return new pb7(this.a);
    }

    public final wa7 c(String str, zb7 zb7Var) {
        zb7Var.getClass();
        return (wa7) this.a.put(str, zb7Var);
    }
}
