package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class u3b {
    public static final long a = qt.M(Float.NaN, 0);
    public static final /* synthetic */ int b = 0;

    public static final t3b a(t3b t3bVar, int i, int i2, long j, h4h h4hVar, pjb pjbVar, yu7 yu7Var, int i3, int i4, e5h e5hVar) {
        long j2;
        int i5 = i;
        int i6 = i2;
        long j3 = j;
        h4h h4hVar2 = h4hVar;
        pjb pjbVar2 = pjbVar;
        yu7 yu7Var2 = yu7Var;
        int i7 = i3;
        int i8 = i4;
        e5h e5hVar2 = e5hVar;
        if (i5 == 0 || i5 == t3bVar.b) {
            if ((j3 & 1095216660480L) == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                if (e6h.a(j3, t3bVar.d)) {
                }
            }
            if ((h4hVar2 == null || h4hVar2.equals(t3bVar.e)) && ((i6 == 0 || i6 == t3bVar.c) && ((pjbVar2 == null || pjbVar2.equals(t3bVar.f)) && ((yu7Var2 == null || yu7Var2.equals(t3bVar.g)) && ((i7 == 0 || i7 == t3bVar.h) && ((i8 == 0 || i8 == t3bVar.i) && (e5hVar2 == null || e5hVar2.equals(t3bVar.j)))))))) {
                return t3bVar;
            }
        } else {
            j2 = 0;
        }
        if ((j3 & 1095216660480L) == j2) {
            j3 = t3bVar.d;
        }
        if (h4hVar2 == null) {
            h4hVar2 = t3bVar.e;
        }
        if (i5 == 0) {
            i5 = t3bVar.b;
        }
        if (i6 == 0) {
            i6 = t3bVar.c;
        }
        pjb pjbVar3 = t3bVar.f;
        if (pjbVar3 != null && pjbVar2 == null) {
            pjbVar2 = pjbVar3;
        }
        if (yu7Var2 == null) {
            yu7Var2 = t3bVar.g;
        }
        if (i7 == 0) {
            i7 = t3bVar.h;
        }
        if (i8 == 0) {
            i8 = t3bVar.i;
        }
        if (e5hVar2 == null) {
            e5hVar2 = t3bVar.j;
        }
        return new t3b(i5, i6, j3, h4hVar2, pjbVar2, yu7Var2, i7, i8, e5hVar2);
    }
}
