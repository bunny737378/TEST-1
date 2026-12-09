package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class uw0 {
    public final ew0 a;
    public final iy0 b;
    public final vc8 c;
    public final uqi d;
    public final c83 e;
    public final c83 f;

    public uw0(ew0 ew0Var, zsg zsgVar, Map map, iy0 iy0Var, vc8 vc8Var, uqi uqiVar) {
        byte b;
        ja3 ja3Var;
        ew0Var.getClass();
        LinkedHashMap linkedHashMap = ew0Var.p;
        zsgVar.getClass();
        map.getClass();
        iy0Var.getClass();
        vc8Var.getClass();
        uqiVar.getClass();
        this.a = ew0Var;
        this.b = iy0Var;
        this.c = vc8Var;
        this.d = uqiVar;
        ws4 ws4Var = wv0.z;
        ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
        Iterator it = ws4Var.iterator();
        while (true) {
            byte b2 = 1;
            b = 3;
            ja3Var = null;
            if (!it.hasNext()) {
                break;
            }
            wv0 wv0Var = (wv0) it.next();
            byte b3 = 0;
            arrayList.add(new c83(new c83(bv3.n(bv3.n((rg5) jk8.R(wv0Var, linkedHashMap), (rg5) jk8.R(wv0Var, ew0Var.q), zsgVar.g, ((yc1) jk8.R(wv0Var, map)).c(), ((yc1) jk8.R(wv0Var, map)).k, new ow0(wv0Var, null)), zsgVar.H(wv0Var), new jog(zsgVar.a.b(), zsgVar, wv0Var, (byte) 11), ((yc1) jk8.R(wv0Var, map)).d(), di5.b((rg5) jk8.R(wv0Var, linkedHashMap), new iw0(ja3Var, this, wv0Var, b2)), new pw0(null)), ((yc1) jk8.R(wv0Var, map)).j, new qw0(b, ja3Var, b3), (byte) 1), di5.b((rg5) jk8.R(wv0Var, linkedHashMap), new iw0(ja3Var, this, wv0Var, b3)), new qw0(b, ja3Var, b2), (byte) 1));
        }
        nw0 nw0Var = new nw0((rg5[]) ql2.y1(arrayList).toArray(new rg5[0]), (byte) 0);
        vc8 vc8Var2 = this.c;
        c83 c83Var = new c83(nw0Var, new c83(vc8Var2.e, vc8Var2.f, new qw0(b, ja3Var, (byte) 2), (byte) 1), new qw0(b, ja3Var, b), (byte) 1);
        this.e = c83Var;
        ws4 ws4Var2 = wv0.z;
        ArrayList arrayList2 = new ArrayList(rl2.t0(ws4Var2, 10));
        g2 g2Var = new g2(ws4Var2);
        while (g2Var.hasNext()) {
            arrayList2.add(this.c.c((wv0) g2Var.next()));
        }
        this.f = new c83(c83Var, new nw0((rg5[]) ql2.y1(arrayList2).toArray(new rg5[0]), (byte) 1), new qw0(b, ja3Var, (byte) 4), (byte) 1);
    }

    public final v2 a() {
        ws4 ws4Var = wv0.z;
        ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            wv0 wv0Var = (wv0) g2Var.next();
            ew0 ew0Var = this.a;
            ew0Var.getClass();
            wv0Var.getClass();
            arrayList.add(new hw0(wv0Var, ((Boolean) ((l5g) jk8.R(wv0Var, ew0Var.p)).getValue()).booleanValue(), ((Boolean) ((l5g) jk8.R(wv0Var, ew0Var.q)).getValue()).booleanValue(), false, null));
        }
        return ayc.k0(arrayList);
    }
}
