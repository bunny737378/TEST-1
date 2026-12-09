package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class eki {
    public final yc7 a;
    public final List b;
    public final int c;

    public eki(yc7 yc7Var, List list, int i) {
        list.getClass();
        this.a = yc7Var;
        this.b = list;
        this.c = i;
    }

    public final String a(boolean z) {
        String name;
        yc7 yc7Var = this.a;
        kg2 kg2Var = yc7Var instanceof kg2 ? (kg2) yc7Var : null;
        Class clsG = kg2Var != null ? ual.G(kg2Var) : null;
        int i = this.c;
        if (clsG == null) {
            name = yc7Var.toString();
        } else if ((i & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (!clsG.isArray()) {
            name = (z && clsG.isPrimitive()) ? ual.H((kg2) yc7Var).getName() : clsG.getName();
        } else if (clsG.equals(boolean[].class)) {
            name = "kotlin.BooleanArray";
        } else if (clsG.equals(char[].class)) {
            name = "kotlin.CharArray";
        } else if (clsG.equals(byte[].class)) {
            name = "kotlin.ByteArray";
        } else if (clsG.equals(short[].class)) {
            name = "kotlin.ShortArray";
        } else if (clsG.equals(int[].class)) {
            name = "kotlin.IntArray";
        } else if (clsG.equals(float[].class)) {
            name = "kotlin.FloatArray";
        } else if (clsG.equals(long[].class)) {
            name = "kotlin.LongArray";
        } else {
            name = clsG.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        }
        return cg5.m(name, this.b.isEmpty() ? "" : ql2.R0(this.b, ", ", "<", ">", new w4i(this, (byte) 15), 24), (i & 1) != 0 ? "?" : "");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof eki)) {
            return false;
        }
        eki ekiVar = (eki) obj;
        return this.a.equals(ekiVar.a) && e77.i(this.b, ekiVar.b) && this.c == ekiVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return a(false).concat(" (Kotlin reflection is not available)");
    }
}
