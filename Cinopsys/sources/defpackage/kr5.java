package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class kr5 {
    public final ArrayList a;
    public long b;
    public long c;
    public boolean d;
    public long e;

    public kr5(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
        this.b = 0L;
        this.c = 0L;
        this.d = false;
    }

    public final boolean a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        kr5 kr5Var = (kr5) obj;
        return this.b == kr5Var.b && this.c == kr5Var.c && this.d == kr5Var.d && this.a.equals(kr5Var.a);
    }

    public final int b() {
        return this.a.hashCode() + tb2.d(bjb.d(Long.hashCode(this.b) * 31, 31, this.c), 31, this.d);
    }

    public boolean equals(Object obj) {
        return (obj instanceof kr5) && a(obj) && this.e == ((kr5) obj).e;
    }

    public int hashCode() {
        return Long.hashCode(this.e) + (b() * 31);
    }

    public String toString() {
        return "FrameData(frameStartNanos=" + this.b + ", frameDurationUiNanos=" + this.c + ", frameDurationCpuNanos=" + this.e + ", isJank=" + this.d + ", states=" + this.a + ')';
    }
}
