package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class vb6 extends ojg implements ut5 {
    public final /* synthetic */ float A;
    public final /* synthetic */ float B;
    public Object C;
    public Object D;
    public Object E;
    public Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb6(float f, do7 do7Var, float f2, float f3, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, s9g s9gVar, Object obj, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = f;
        this.C = do7Var;
        this.A = f2;
        this.B = f3;
        this.D = e4aVar;
        this.E = e4aVar2;
        this.F = e4aVar3;
        this.G = s9gVar;
        this.y = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((vb6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((vb6) v((ja3) obj2, (efc) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.G;
        switch (b) {
            case 0:
                Object obj3 = this.y;
                return new vb6(this.z, (do7) this.C, this.A, this.B, (e4a) this.D, (e4a) this.E, (e4a) this.F, (s9g) obj2, obj3, ja3Var);
            default:
                vb6 vb6Var = new vb6((l7k) obj2, this.z, this.A, this.B, ja3Var);
                vb6Var.y = obj;
                return vb6Var;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        p1f p1fVar;
        lv4 lv4Var;
        Object objA;
        String str;
        String str2;
        byte b = this.w;
        Object obj2 = this.G;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    o1d o1dVar = new o1d();
                    final do7 do7Var = (do7) this.C;
                    final e4a e4aVar = (e4a) this.D;
                    final e4a e4aVar2 = (e4a) this.E;
                    final e4a e4aVar3 = (e4a) this.F;
                    final float f = this.z;
                    final float f2 = this.A;
                    final float f3 = this.B;
                    rg5 rg5VarA0 = leg.a0(new my0(e77.W(new et5() { // from class: sb6
                        @Override // defpackage.et5
                        public final Object b() {
                            ef8 ef8Var = xb6.a;
                            if (((Number) ((et5) e4aVar.getValue()).b()).floatValue() >= f) {
                                return null;
                            }
                            float f4 = 0.0f;
                            if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                                return Float.valueOf(0.0f);
                            }
                            vhd vhdVar = (vhd) e4aVar3.getValue();
                            if (vhdVar == null) {
                                return null;
                            }
                            float fH = ((c4b) do7Var.d.c).h() * 0.5f;
                            float f5 = f3;
                            if (f5 <= 0.0f) {
                                return null;
                            }
                            int i = vhdVar.a;
                            float[] fArr = vhdVar.b;
                            float f6 = i / f5;
                            int iU = zsk.u((int) Math.floor(fH * f6), 0, fArr.length);
                            int iU2 = zsk.u((int) Math.ceil((fH + f2) * f6), 0, fArr.length);
                            if (iU >= iU2) {
                                return null;
                            }
                            for (int i2 = iU; i2 < iU2; i2++) {
                                f4 += fArr[i2];
                            }
                            return Float.valueOf(f4 / (iU2 - iU));
                        }
                    }), o1dVar, (byte) 7));
                    ly0 ly0Var = new ly0(obj2, this.y, (byte) 13);
                    this.x = true;
                    if (rg5VarA0.a(ly0Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            default:
                efc efcVar = (efc) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    p1fVar = efcVar.a;
                    lv4Var = efcVar.b;
                    String str3 = p1fVar.a;
                    String str4 = efcVar.c;
                    l7k l7kVar = (l7k) obj2;
                    wh9 wh9Var = wh9.u;
                    Integer num = p1fVar.b;
                    String str5 = p1fVar.o;
                    float f4 = this.z;
                    float f5 = this.A;
                    int i = (int) (f4 * f5);
                    int i2 = (int) (this.B * f5);
                    this.y = null;
                    this.C = p1fVar;
                    this.D = lv4Var;
                    this.E = str3;
                    this.F = str4;
                    this.x = true;
                    objA = l7kVar.a(wh9Var, num, str3, str5, i, i2, this);
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                    str = str3;
                    str2 = str4;
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    String str6 = (String) this.F;
                    String str7 = (String) this.E;
                    lv4 lv4Var2 = (lv4) this.D;
                    p1f p1fVar2 = (p1f) this.C;
                    d26.N(obj);
                    lv4Var = lv4Var2;
                    p1fVar = p1fVar2;
                    str2 = str6;
                    str = str7;
                    objA = obj;
                }
                Bitmap bitmap = (Bitmap) objA;
                int i3 = lv4Var.c;
                int i4 = lv4Var.d;
                String strX = lt4.x(i3, i4);
                int i5 = lv4Var.c;
                int i6 = lv4Var.d;
                int i7 = p1fVar.y;
                String str8 = p1fVar.a;
                float fT = i7 > 0 ? zsk.t(p1fVar.x / i7, 0.0f, 1.0f) : 0.0f;
                ConcurrentHashMap concurrentHashMap = m7k.a;
                str8.getClass();
                boolean zContainsKey = m7k.a.containsKey(str8);
                StringBuilder sbN = b3.n("cinopsys://progress/shows/watching?show=", lv4Var.c, str8, "&season=", "&episode=");
                sbN.append(i4);
                return new yqi(str, str2, bitmap, strX, i5, i6, fT, zContainsKey, sbN.toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb6(l7k l7kVar, float f, float f2, float f3, ja3 ja3Var) {
        super(2, ja3Var);
        this.G = l7kVar;
        this.z = f;
        this.A = f2;
        this.B = f3;
    }
}
