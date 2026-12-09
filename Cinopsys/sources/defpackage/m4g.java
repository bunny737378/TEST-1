package defpackage;

import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class m4g implements t04 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public m4g(char c) {
        this.a = c;
    }

    @Override // defpackage.t04
    public final int a(s04 s04Var, s04 s04Var2) {
        int size = s04Var.a.size();
        LinkedList<t04> linkedList = this.c;
        for (t04 t04Var : linkedList) {
            if (t04Var.c() <= size) {
                return t04Var.a(s04Var, s04Var2);
            }
        }
        t04Var = (t04) linkedList.getFirst();
        return t04Var.a(s04Var, s04Var2);
    }

    @Override // defpackage.t04
    public final char b() {
        return this.a;
    }

    @Override // defpackage.t04
    public final int c() {
        return this.b;
    }

    @Override // defpackage.t04
    public final char d() {
        return this.a;
    }

    public final void e(t04 t04Var) {
        int iC = t04Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            t04 t04Var2 = (t04) listIterator.next();
            int iC2 = t04Var2.c();
            if (iC > iC2) {
                listIterator.previous();
                listIterator.add(t04Var);
                return;
            } else if (iC == iC2) {
                String strValueOf = String.valueOf(t04Var2);
                String strValueOf2 = String.valueOf(t04Var);
                StringBuilder sb = new StringBuilder("Cannot add two delimiter processors for char '");
                sb.append(this.a);
                sb.append("' and minimum length ");
                sb.append(iC);
                sb.append("; conflicting processors: ");
                ds.i(bjb.t(sb, strValueOf, ", ", strValueOf2));
                return;
            }
        }
        linkedList.add(t04Var);
        this.b = iC;
    }
}
