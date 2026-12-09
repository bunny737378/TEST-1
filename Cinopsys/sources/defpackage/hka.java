package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class hka implements id7 {
    public static final hka a = new hka();
    public static final id7 b;
    public static final i9e c;

    static {
        id7 id7VarC = rn3.C(ocg.a);
        b = id7VarC;
        c = id7VarC.e();
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String str = (String) b.c(jv3Var);
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -907680051) {
            if (str.equals("scroll")) {
                return e4g.SCROLL;
            }
            return null;
        }
        if (iHashCode != 3387192) {
            if (iHashCode != 1544803905 || !str.equals("default")) {
                return null;
            }
        } else if (!str.equals("none")) {
            return null;
        }
        return e4g.NONE;
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        throw new zca("Serialization is not implemented because it is not needed.");
    }

    @Override // defpackage.id7
    public final i9e e() {
        return c;
    }
}
