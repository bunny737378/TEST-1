package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class c27 {
    public final /* synthetic */ byte a;
    public final bl6 b;
    public final bl6 c;
    public final bl6 d;
    public final bl6 e;
    public final Serializable f;

    /* JADX WARN: Multi-variable type inference failed */
    public c27(c27[] c27VarArr) {
        final byte b = 0;
        this.a = (byte) 0;
        this.f = c27VarArr;
        int length = c27VarArr.length;
        final bl6[] bl6VarArr = new bl6[length];
        for (int i = 0; i < length; i++) {
            bl6VarArr[i] = ((c27[]) this.f)[i].b();
        }
        final byte b2 = 1;
        this.b = new bl6(new ut5() { // from class: hyi
            @Override // defpackage.ut5
            public final Object p(Object obj, Object obj2) {
                float fU;
                byte b3 = b2;
                bl6[] bl6VarArr2 = bl6VarArr;
                kib kibVar = (kib) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fU = fcb.u(kibVar, false, bl6VarArr2, fFloatValue);
                        break;
                    default:
                        fU = fcb.u(kibVar, true, bl6VarArr2, fFloatValue);
                        break;
                }
                return Float.valueOf(fU);
            }
        }, (byte) 1);
        int length2 = ((c27[]) this.f).length;
        final bl6[] bl6VarArr2 = new bl6[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            bl6VarArr2[i2] = ((c27[]) this.f)[i2].d();
        }
        this.c = new bl6(new ut5() { // from class: al6
            @Override // defpackage.ut5
            public final Object p(Object obj, Object obj2) {
                float fU;
                byte b3 = b2;
                bl6[] bl6VarArr3 = bl6VarArr2;
                kib kibVar = (kib) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fU = fcb.u(kibVar, false, bl6VarArr3, fFloatValue);
                        break;
                    default:
                        fU = fcb.u(kibVar, true, bl6VarArr3, fFloatValue);
                        break;
                }
                return Float.valueOf(fU);
            }
        }, (byte) 0);
        int length3 = ((c27[]) this.f).length;
        final bl6[] bl6VarArr3 = new bl6[length3];
        for (int i3 = 0; i3 < length3; i3++) {
            bl6VarArr3[i3] = ((c27[]) this.f)[i3].c();
        }
        this.d = new bl6(new ut5() { // from class: hyi
            @Override // defpackage.ut5
            public final Object p(Object obj, Object obj2) {
                float fU;
                byte b3 = b;
                bl6[] bl6VarArr4 = bl6VarArr3;
                kib kibVar = (kib) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fU = fcb.u(kibVar, false, bl6VarArr4, fFloatValue);
                        break;
                    default:
                        fU = fcb.u(kibVar, true, bl6VarArr4, fFloatValue);
                        break;
                }
                return Float.valueOf(fU);
            }
        }, (byte) 1);
        int length4 = ((c27[]) this.f).length;
        final bl6[] bl6VarArr4 = new bl6[length4];
        for (int i4 = 0; i4 < length4; i4++) {
            bl6VarArr4[i4] = ((c27[]) this.f)[i4].a();
        }
        this.e = new bl6(new ut5() { // from class: al6
            @Override // defpackage.ut5
            public final Object p(Object obj, Object obj2) {
                float fU;
                byte b3 = b;
                bl6[] bl6VarArr5 = bl6VarArr4;
                kib kibVar = (kib) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fU = fcb.u(kibVar, false, bl6VarArr5, fFloatValue);
                        break;
                    default:
                        fU = fcb.u(kibVar, true, bl6VarArr5, fFloatValue);
                        break;
                }
                return Float.valueOf(fU);
            }
        }, (byte) 0);
    }

    public final bl6 a() {
        byte b = this.a;
        return this.e;
    }

    public final bl6 b() {
        byte b = this.a;
        return this.b;
    }

    public final bl6 c() {
        byte b = this.a;
        return this.d;
    }

    public final bl6 d() {
        byte b = this.a;
        return this.c;
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                return ze0.U0(57, (c27[]) obj);
            default:
                String str = (String) obj;
                return str != null ? lra.p("RectRulers(", str, ")") : super.toString();
        }
    }

    public c27(String str) {
        this.a = (byte) 1;
        this.f = str;
        this.b = new bl6(null, (byte) 1);
        this.c = new bl6(null, (byte) 0);
        this.d = new bl6(null, (byte) 1);
        this.e = new bl6(null, (byte) 0);
    }
}
