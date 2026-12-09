package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class la7 implements id7 {
    public static final la7 a = new la7();
    public static final ka7 b = ka7.b;

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        e9e.e(jv3Var);
        return new ja7((List) new le0(ab7.a).j(jv3Var));
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ja7 ja7Var = (ja7) obj;
        ja7Var.getClass();
        e9e.f(yp4Var);
        ab7 ab7Var = ab7.a;
        i9e i9eVarE = ab7Var.e();
        i9eVarE.getClass();
        ke0 ke0Var = new ke0(i9eVarE);
        int size = ja7Var.size();
        i13 i13VarC = yp4Var.c(ke0Var);
        Iterator<wa7> it = ja7Var.iterator();
        for (int i = 0; i < size; i++) {
            i13VarC.o(ke0Var, i, ab7Var, it.next());
        }
        i13VarC.a(ke0Var);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
