package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class rt3 {
    public static final qt3 Companion = new qt3();

    public abstract int a();

    public int b() {
        return (int) (h() / 3600000000000L);
    }

    public int c() {
        return (int) ((h() % 3600000000000L) / 60000000000L);
    }

    public final int d() {
        return (int) (g() % 12);
    }

    public int e() {
        return (int) (h() % 1000000000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rt3)) {
            return false;
        }
        rt3 rt3Var = (rt3) obj;
        return g() == rt3Var.g() && a() == rt3Var.a() && h() == rt3Var.h();
    }

    public int f() {
        return (int) ((h() % 60000000000L) / 1000000000);
    }

    public abstract long g();

    public long h() {
        return 0L;
    }

    public final int hashCode() {
        return Long.hashCode(h()) + ((a() + (Long.hashCode(g()) * 31)) * 31);
    }

    public final String toString() {
        int i;
        Object objValueOf;
        StringBuilder sb = new StringBuilder();
        if (g() > 0 || a() > 0 || h() > 0 || ((g() | h()) == 0 && a() == 0)) {
            i = 1;
        } else {
            sb.append('-');
            i = -1;
        }
        sb.append('P');
        if (((int) (g() / 12)) != 0) {
            sb.append(((int) (g() / 12)) * i);
            sb.append('Y');
        }
        if (d() != 0) {
            sb.append(d() * i);
            sb.append('M');
        }
        if (a() != 0) {
            sb.append(a() * i);
            sb.append('D');
        }
        String str = "";
        String str2 = "T";
        if (b() != 0) {
            sb.append("T");
            sb.append(b() * i);
            sb.append('H');
            str2 = "";
        }
        if (c() != 0) {
            sb.append(str2);
            sb.append(c() * i);
            sb.append('M');
        } else {
            str = str2;
        }
        if ((f() | e()) != 0) {
            sb.append(str);
            if (f() != 0) {
                objValueOf = Integer.valueOf(f() * i);
            } else {
                objValueOf = e() * i < 0 ? "-0" : "0";
            }
            sb.append(objValueOf);
            if (e() != 0) {
                sb.append('.');
                sb.append(xcg.d1(9, String.valueOf(Math.abs(e()))));
            }
            sb.append('S');
        }
        if (sb.length() == 1) {
            sb.append("0D");
        }
        return sb.toString();
    }
}
