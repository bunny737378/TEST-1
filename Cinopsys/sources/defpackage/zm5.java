package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zm5 extends pzi {
    public final wv0 b;
    public final yia c;
    public final jbb d;
    public final Map e;
    public final ef8 f = new ef8("FollowedPeopleViewModel");
    public final n5g g;
    public final oyc h;
    public final LinkedHashSet i;

    public zm5(wv0 wv0Var, yia yiaVar, jbb jbbVar, Map map, cja cjaVar) {
        this.b = wv0Var;
        this.c = yiaVar;
        this.d = jbbVar;
        this.e = map;
        n5g n5gVarA = o5g.a(new vm5());
        this.g = n5gVarA;
        this.h = rn3.s(n5gVarA);
        this.i = new LinkedHashSet();
        ja3 ja3Var = null;
        i53.A(e9e.r(this), null, null, new n93(this, ja3Var, (byte) 19), 3);
        Context context = ((kck) cjaVar).a;
        context.getClass();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        ual.Q(new kh5(new yj(gckVarE.f("followed_people_birthdays"), (byte) 6), new k6((Object) this, ja3Var, (byte) 25), (byte) 2), e9e.r(this));
    }

    public final void e(um5 um5Var, boolean z) {
        um5Var.getClass();
        um5 um5Var2 = um5.v;
        n5g n5gVar = this.g;
        if (um5Var == um5Var2 && ((vm5) n5gVar.getValue()).d() != um5Var && ((vm5) n5gVar.getValue()).c()) {
            return;
        }
        while (true) {
            Object value = n5gVar.getValue();
            um5 um5Var3 = um5Var;
            boolean z2 = z;
            if (n5gVar.i(value, vm5.a((vm5) value, null, um5Var3, z2, false, 19))) {
                i53.A(e9e.r(this), null, null, new sj2((pzi) this, (Object) um5Var3, z2, (ja3) null, (byte) 3), 3);
                return;
            } else {
                um5Var = um5Var3;
                z = z2;
            }
        }
    }
}
