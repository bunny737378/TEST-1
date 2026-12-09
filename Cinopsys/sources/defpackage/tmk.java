package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tmk {
    public final int a;
    public final glk b;

    public tmk(glk glkVar, int i) {
        if (glkVar == null) {
            ds.i("format options cannot be null");
            throw null;
        }
        if (i < 0) {
            ds.i(bjb.s(new StringBuilder(String.valueOf(i).length() + 15), "invalid index: ", i));
            throw null;
        }
        this.a = i;
        this.b = glkVar;
    }

    public void a(clk clkVar, Object obj) {
        clkVar.a(Integer.valueOf(obj.hashCode()), flk.HEX, this.b);
    }

    public final int b() {
        return this.a;
    }

    public final void c(clk clkVar, Object[] objArr) {
        StringBuilder sb = clkVar.e;
        int length = objArr.length;
        int i = this.a;
        if (i >= length) {
            sb.append("[ERROR: MISSING LOG ARGUMENT]");
            return;
        }
        Object obj = objArr[i];
        if (obj != null) {
            a(clkVar, obj);
        } else {
            sb.append("null");
        }
    }
}
