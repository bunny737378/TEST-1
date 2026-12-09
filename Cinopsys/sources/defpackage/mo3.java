package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class mo3 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo3(mp3 mp3Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.w = (byte) 0;
        this.y = mp3Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 3;
        switch (b) {
            case 0:
                return new mo3((mp3) this.y, (ja3) obj3).x(woiVar);
            case 1:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                mo3 mo3Var = new mo3(b2, (ja3) obj3, (byte) 1);
                mo3Var.y = (a7a) obj;
                mo3Var.x = zBooleanValue;
                return mo3Var.x(woiVar);
            case 2:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                mo3 mo3Var2 = new mo3(b2, (ja3) obj3, (byte) 2);
                mo3Var2.y = (ki8) obj;
                mo3Var2.x = zBooleanValue2;
                return mo3Var2.x(woiVar);
            case 3:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                mo3 mo3Var3 = new mo3(b2, (ja3) obj3, b2);
                mo3Var3.y = (ze) obj;
                mo3Var3.x = zBooleanValue3;
                return mo3Var3.x(woiVar);
            case 4:
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                mo3 mo3Var4 = new mo3(b2, (ja3) obj3, (byte) 4);
                mo3Var4.y = (wv0) obj;
                mo3Var4.x = zBooleanValue4;
                return mo3Var4.x(woiVar);
            case 5:
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                mo3 mo3Var5 = new mo3(b2, (ja3) obj3, (byte) 5);
                mo3Var5.x = zBooleanValue5;
                mo3Var5.y = (y95) obj2;
                return mo3Var5.x(woiVar);
            default:
                ((Boolean) obj2).getClass();
                mo3 mo3Var6 = new mo3(b2, (ja3) obj3, (byte) 6);
                mo3Var6.y = (eb5) obj;
                return mo3Var6.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws IOException {
        String str;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        ea8 ea8VarA = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    mp3 mp3Var = (mp3) this.y;
                    this.x = true;
                    if (mp3Var.a(this) == jc3Var) {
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
            case 1:
                a7a a7aVar = (a7a) this.y;
                boolean z2 = this.x;
                d26.N(obj);
                return new k3b(a7aVar, Boolean.valueOf(z2));
            case 2:
                ki8 ki8Var = (ki8) this.y;
                boolean z3 = this.x;
                d26.N(obj);
                return ki8.a(ki8Var, null, false, null, null, z3, 1023);
            case 3:
                ze zeVar = (ze) this.y;
                boolean z4 = this.x;
                d26.N(obj);
                if (!z4 || zeVar == null) {
                    return null;
                }
                gu3 gu3Var = gu3.a;
                if (gu3.A() < zeVar.a()) {
                    return zeVar;
                }
                return null;
            case 4:
                wv0 wv0Var = (wv0) this.y;
                boolean z5 = this.x;
                d26.N(obj);
                return new k3b(wv0Var, Boolean.valueOf(z5));
            case 5:
                boolean z6 = this.x;
                y95 y95Var = (y95) this.y;
                d26.N(obj);
                if (y95Var != null) {
                    String strB = y95Var.b();
                    ea8VarA = y95Var.a();
                    str = strB;
                } else {
                    str = null;
                }
                return new q95(z6, str, ea8VarA);
            default:
                eb5 eb5Var = (eb5) this.y;
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    if (!eb5Var.c.get()) {
                        Object objO0 = v7h.o0(eb5Var.a, new ro3(eb5Var, null), this);
                        return objO0 == jc3Var ? jc3Var : objO0;
                    }
                    ds.r("This scope has already been closed.");
                } else {
                    if (z7) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mo3(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
