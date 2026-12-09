package defpackage;

import android.os.Build;
import android.os.DeadObjectException;
import android.view.SoundEffectConstants;

/* JADX INFO: loaded from: classes.dex */
public final class u9i implements ut5 {
    public final /* synthetic */ byte q;
    public final Object t;

    public /* synthetic */ u9i(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                byte[] bArr = (byte[]) obj;
                String str = (String) obj2;
                bArr.getClass();
                str.getClass();
                return ((bm2) obj3).p(f2i.Companion.serializer(), bArr, str);
            case 1:
                byte[] bArr2 = (byte[]) obj;
                String str2 = (String) obj2;
                bArr2.getClass();
                str2.getClass();
                return ((bm2) obj3).p(sbi.Companion.serializer(), bArr2, str2);
            case 2:
                byte[] bArr3 = (byte[]) obj;
                String str3 = (String) obj2;
                bArr3.getClass();
                str3.getClass();
                return ((bm2) obj3).p(m0i.Companion.serializer(), bArr3, str3);
            case 3:
                byte[] bArr4 = (byte[]) obj;
                String str4 = (String) obj2;
                bArr4.getClass();
                str4.getClass();
                return ((bm2) obj3).o(b7j.Companion.serializer(), bArr4, str4);
            case 4:
                byte[] bArr5 = (byte[]) obj;
                String str5 = (String) obj2;
                bArr5.getClass();
                str5.getClass();
                return ((bm2) obj3).o(ezh.Companion.serializer(), bArr5, str5);
            case 5:
                byte[] bArr6 = (byte[]) obj;
                String str6 = (String) obj2;
                bArr6.getClass();
                str6.getClass();
                return ((bm2) obj3).p(ax1.Companion.serializer(), bArr6, str6);
            case 6:
                byte[] bArr7 = (byte[]) obj;
                String str7 = (String) obj2;
                bArr7.getClass();
                str7.getClass();
                return ((bm2) obj3).o(afi.Companion.serializer(), bArr7, str7);
            case 7:
                byte[] bArr8 = (byte[]) obj;
                String str8 = (String) obj2;
                bArr8.getClass();
                str8.getClass();
                return ((bm2) obj3).p(wbi.Companion.serializer(), bArr8, str8);
            case 8:
                byte[] bArr9 = (byte[]) obj;
                String str9 = (String) obj2;
                bArr9.getClass();
                str9.getClass();
                return ((bm2) obj3).p(mui.Companion.serializer(), bArr9, str9);
            case 9:
                byte[] bArr10 = (byte[]) obj;
                String str10 = (String) obj2;
                bArr10.getClass();
                str10.getClass();
                return ((bm2) obj3).p(wa7.Companion.serializer(), bArr10, str10);
            default:
                int iD = ((fj5) obj).d();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                Integer numC = pj5.c(iD);
                if (numC != null) {
                    int iIntValue = numC.intValue();
                    try {
                        ((gt) obj3).playSoundEffect(Build.VERSION.SDK_INT >= 31 ? s50.b(iIntValue, zBooleanValue) : SoundEffectConstants.getContantForFocusDirection(iIntValue));
                        break;
                    } catch (DeadObjectException unused) {
                    }
                }
                return woi.a;
        }
    }
}
