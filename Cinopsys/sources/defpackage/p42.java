package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class p42 {
    public int q;
    public Object t;

    public p42() {
        this.t = new je0();
    }

    public abstract hak c(hak hakVar, List list);

    public abstract j27 d(n9k n9kVar, j27 j27Var);

    public final void e(char[] cArr) {
        cArr.getClass();
        synchronized (this) {
            int i = this.q;
            if (cArr.length + i < we0.a) {
                this.q = i + cArr.length;
                ((je0) this.t).addLast(cArr);
            }
        }
    }

    public final char[] f(int i) {
        char[] cArr;
        synchronized (this) {
            je0 je0Var = (je0) this.t;
            cArr = null;
            char[] cArr2 = (char[]) (je0Var.isEmpty() ? null : je0Var.removeLast());
            if (cArr2 != null) {
                this.q -= cArr2.length;
                cArr = cArr2;
            }
        }
        return cArr == null ? new char[i] : cArr;
    }

    public p42(int i) {
        this.q = i;
    }

    public void a(n9k n9kVar) {
    }

    public void b(n9k n9kVar) {
    }
}
