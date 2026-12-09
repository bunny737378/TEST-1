package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a0h extends ozg {
    public final String b;
    public final int c;
    public final gt5 d;

    public a0h(Object obj, String str, int i, gt5 gt5Var) {
        super(obj);
        this.b = str;
        this.c = i;
        this.d = gt5Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuItem(key=");
        sb.append(this.a);
        sb.append(", label=\"");
        sb.append(this.b);
        sb.append("\", leadingIcon=");
        return bjb.r(sb, this.c, ")");
    }
}
