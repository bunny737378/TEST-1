package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class e2 extends v7h {
    public final /* synthetic */ byte e = 1;
    public final /* synthetic */ f2 f;
    public final /* synthetic */ String g;
    public final Object h;

    public e2(f2 f2Var, String str) {
        this.f = f2Var;
        this.g = str;
        this.h = f2Var.b.b;
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void A(long j) {
        String str;
        switch (this.e) {
            case 1:
                if (j == 0) {
                    str = "0";
                } else if (j > 0) {
                    str = Long.toString(j, 10);
                } else {
                    char[] cArr = new char[64];
                    long j2 = (j >>> 1) / 5;
                    int i = 63;
                    cArr[63] = Character.forDigit((int) (j - (j2 * 10)), 10);
                    while (j2 > 0) {
                        i--;
                        cArr[i] = Character.forDigit((int) (j2 % 10), 10);
                        j2 /= 10;
                    }
                    str = new String(cArr, i, 64 - i);
                }
                v0(str);
                break;
            default:
                super.A(j);
                break;
        }
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void D(String str) {
        switch (this.e) {
            case 0:
                str.getClass();
                this.f.M(new jb7(str, false, (i9e) this.h), this.g);
                break;
            default:
                super.D(str);
                break;
        }
    }

    @Override // defpackage.yp4
    public final bm2 b() {
        switch (this.e) {
            case 0:
                return this.f.b.b;
            default:
                return (bm2) this.h;
        }
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void i(short s) {
        switch (this.e) {
            case 1:
                v0(String.valueOf(s & 65535));
                break;
            default:
                super.i(s);
                break;
        }
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void k(byte b) {
        switch (this.e) {
            case 1:
                v0(String.valueOf(b & 255));
                break;
            default:
                super.k(b);
                break;
        }
    }

    public final void v0(String str) {
        str.getClass();
        this.f.M(new jb7(str, false, null), this.g);
    }

    @Override // defpackage.v7h, defpackage.yp4
    public final void y(int i) {
        switch (this.e) {
            case 1:
                v0(Long.toString(((long) i) & 4294967295L, 10));
                break;
            default:
                super.y(i);
                break;
        }
    }

    public e2(f2 f2Var, String str, i9e i9eVar) {
        this.f = f2Var;
        this.g = str;
        this.h = i9eVar;
    }
}
