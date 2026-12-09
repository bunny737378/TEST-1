package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ra6 extends znk {
    public final /* synthetic */ byte t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ra6(byte b) {
        super((byte) 4);
        this.t = b;
    }

    @Override // defpackage.znk
    public final void A(String str) {
        switch (this.t) {
            case 0:
                str.getClass();
                String[] strArr = do6.a;
                int i = 0;
                int i2 = 0;
                while (i < str.length()) {
                    int i3 = i2 + 1;
                    if (go6.a.a(str.charAt(i))) {
                        throw new pt3(str, i2, (byte) 1);
                    }
                    i++;
                    i2 = i3;
                }
                return;
            default:
                super.A(str);
                return;
        }
    }

    @Override // defpackage.znk
    public final void B(String str) {
        switch (this.t) {
            case 0:
                str.getClass();
                String[] strArr = do6.a;
                int i = 0;
                int i2 = 0;
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    int i3 = i2 + 1;
                    if (e77.s(cCharAt, 32) < 0 && cCharAt != '\t') {
                        throw new pt3(str, i2, (byte) 2);
                    }
                    i++;
                    i2 = i3;
                }
                return;
            default:
                super.B(str);
                return;
        }
    }

    public final x3b a0() {
        return new y3b((Map) this.q, true);
    }
}
