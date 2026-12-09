package defpackage;

import java.io.File;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
public final class sb5 extends a2 {
    public final ArrayDeque u;
    public final /* synthetic */ ub5 v;

    public sb5(ub5 ub5Var) {
        this.v = ub5Var;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.u = arrayDeque;
        File file = (File) ub5Var.b;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new qb5(file));
        } else {
            this.q = (byte) 2;
        }
    }

    @Override // defpackage.a2
    public final void a() {
        File file;
        while (true) {
            ArrayDeque arrayDeque = this.u;
            tb5 tb5Var = (tb5) arrayDeque.peek();
            if (tb5Var == null) {
                file = null;
                break;
            }
            File fileA = tb5Var.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else {
                if (fileA.equals(tb5Var.a) || !fileA.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                    file = fileA;
                    break;
                }
                arrayDeque.push(b(fileA));
            }
        }
        if (file == null) {
            this.q = (byte) 2;
        } else {
            this.t = file;
            this.q = (byte) 1;
        }
    }

    public final ob5 b(File file) {
        int iOrdinal = ((vb5) this.v.c).ordinal();
        if (iOrdinal == 0) {
            return new rb5(file);
        }
        if (iOrdinal == 1) {
            return new pb5(file);
        }
        qp3.c();
        return null;
    }
}
