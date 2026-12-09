package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gl9 implements rod {
    public final o2 a;
    public final dvg b;

    public gl9(dvg dvgVar, o2 o2Var) {
        this.b = dvgVar;
        this.a = o2Var;
    }

    public static gl9 i(dvg dvgVar, o2 o2Var) {
        return new gl9(dvgVar, o2Var);
    }

    @Override // defpackage.rod
    public final void a(Object obj, Object obj2) {
        zod.j(this.b, obj, obj2);
    }

    @Override // defpackage.rod
    public final void b(Object obj) {
        this.b.getClass();
        api apiVar = ((qv5) obj).unknownFields;
        if (apiVar.e) {
            apiVar.e = false;
        }
        lra.z(obj);
        throw null;
    }

    @Override // defpackage.rod
    public final boolean c(Object obj) {
        lra.z(obj);
        throw null;
    }

    @Override // defpackage.rod
    public final qv5 d() {
        o2 o2Var = this.a;
        return o2Var instanceof qv5 ? ((qv5) o2Var).o() : ((kv5) ((qv5) o2Var).j(5)).i();
    }

    @Override // defpackage.rod
    public final int e(qv5 qv5Var) {
        this.b.getClass();
        api apiVar = qv5Var.unknownFields;
        int i = apiVar.d;
        if (i != -1) {
            return i;
        }
        int iC = 0;
        for (int i2 = 0; i2 < apiVar.a; i2++) {
            int i3 = apiVar.b[i2] >>> 3;
            rt1 rt1Var = (rt1) apiVar.c[i2];
            int iC2 = ij2.c(i3) + ij2.b(2) + (ij2.b(1) << 1);
            int iB = ij2.b(3);
            int size = rt1Var.size();
            iC += ij2.c(size) + size + iB + iC2;
        }
        apiVar.d = iC;
        return iC;
    }

    @Override // defpackage.rod
    public final void f(Object obj, ehd ehdVar) {
        lra.z(obj);
        throw null;
    }

    @Override // defpackage.rod
    public final boolean g(qv5 qv5Var, qv5 qv5Var2) {
        this.b.getClass();
        return qv5Var.unknownFields.equals(qv5Var2.unknownFields);
    }

    @Override // defpackage.rod
    public final int h(qv5 qv5Var) {
        this.b.getClass();
        return qv5Var.unknownFields.hashCode();
    }
}
