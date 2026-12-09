package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class m53 {
    public static final a3a a;

    static {
        ned nedVar = in2.e;
        int i = nedVar.c;
        j53 j53Var = new j53(nedVar, nedVar, 1);
        int i2 = nedVar.c;
        tna tnaVar = in2.x;
        int i3 = (tnaVar.c << 6) | i2;
        l53 l53Var = new l53(nedVar, tnaVar, 0);
        int i4 = tnaVar.c | (i2 << 6);
        l53 l53Var2 = new l53(tnaVar, nedVar, 0);
        a3a a3aVar = q47.a;
        a3a a3aVar2 = new a3a();
        a3aVar2.j(i | (i << 6), j53Var);
        a3aVar2.j(i3, l53Var);
        a3aVar2.j(i4, l53Var2);
        a = a3aVar2;
    }
}
