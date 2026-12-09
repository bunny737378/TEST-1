package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dt3 {
    public static final ae0 b;
    public final et3 a;

    static {
        r1d.a.getClass();
        r1d.a.getClass();
        r1d.a.getClass();
        r1d.a.getClass();
        r1d.a.getClass();
        r1d.a.getClass();
        r1d.a.getClass();
        r1d.a.getClass();
        r1d.a.getClass();
        r1d.a.getClass();
        r1d.a.getClass();
        b = new ae0((byte) 20);
    }

    public dt3(et3 et3Var) {
        this.a = et3Var;
    }

    public static o37 a(dt3 dt3Var) {
        dt3Var.getClass();
        et3 et3Var = dt3Var.a;
        vy6 vy6Var = et3Var.c;
        ry6 ry6Var = et3Var.a;
        wui wuiVarB = vy6Var.b();
        bd8 bd8VarF = et3Var.b.f();
        ry6 ry6VarA = ry6Var.a();
        wy6 wy6Var = ry6VarA.a;
        Integer num = wy6Var.a;
        kgk.a("year", num);
        wy6Var.a = Integer.valueOf(num.intValue() % 10000);
        try {
            Integer num2 = ry6Var.a.a;
            num2.getClass();
            long jAddExact = Math.addExact(Math.multiplyExact(num2.intValue() / 10000, 315569520000L), ((ry6VarA.c().q.toEpochDay() * 86400) + ((long) bd8VarF.q.toSecondOfDay())) - ((long) wuiVarB.q.getTotalSeconds()));
            o37 o37Var = o37.u;
            Integer num3 = et3Var.b.f;
            o37 o37VarA = rn3.A(num3 != null ? num3.intValue() : 0, jAddExact);
            if (o37VarA.q == jAddExact) {
                return o37VarA;
            }
            throw new pt3("The parsed date is outside the range representable by Instant");
        } catch (ArithmeticException e) {
            throw new pt3("The parsed date is outside the range representable by Instant", e);
        }
    }

    public final oa8 b() {
        et3 et3Var = this.a;
        return new oa8(et3Var.a.c(), et3Var.b.f());
    }
}
