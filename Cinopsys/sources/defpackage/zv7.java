package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zv7 implements i9e {
    public final i9e a;
    public final i9e b;

    public zv7(i9e i9eVar, i9e i9eVar2) {
        i9eVar.getClass();
        i9eVar2.getClass();
        this.a = i9eVar;
        this.b = i9eVar2;
    }

    @Override // defpackage.i9e
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // defpackage.i9e
    public final int d(String str) {
        str.getClass();
        Integer numG0 = edg.G0(10, str);
        if (numG0 == null) {
            return -3;
        }
        if (numG0.intValue() < 0) {
            numG0 = null;
        }
        if (numG0 != null) {
            return numG0.intValue();
        }
        return -3;
    }

    @Override // defpackage.i9e
    public final dtk e() {
        return idg.G;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zv7)) {
            return false;
        }
        zv7 zv7Var = (zv7) obj;
        return e77.i(this.a, zv7Var.a) && e77.i(this.b, zv7Var.b);
    }

    @Override // defpackage.i9e
    public final int f() {
        return 2;
    }

    @Override // defpackage.i9e
    public final String g(int i) {
        qt.Q(i, "kotlin.collections.LinkedHashMap");
        return String.valueOf(i);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // defpackage.i9e
    public final List i(int i) {
        qt.Q(i, "kotlin.collections.LinkedHashMap");
        return mp4.q;
    }

    @Override // defpackage.i9e
    public final i9e j(int i) {
        qt.Q(i, "kotlin.collections.LinkedHashMap");
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        ds.r("Unreached");
        return null;
    }

    @Override // defpackage.i9e
    public final boolean k(int i) {
        qt.Q(i, "kotlin.collections.LinkedHashMap");
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
