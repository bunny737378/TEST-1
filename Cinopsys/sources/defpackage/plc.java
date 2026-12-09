package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class plc {
    public final Class a;
    public final Class b;

    public plc(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static plc a(Class cls) {
        return new plc(olc.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || plc.class != obj.getClass()) {
            return false;
        }
        plc plcVar = (plc) obj;
        if (this.b.equals(plcVar.b)) {
            return this.a.equals(plcVar.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == olc.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
