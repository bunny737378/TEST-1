package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class jh0 implements la5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ jh0(byte b) {
        this.a = b;
    }

    @Override // defpackage.la5
    public final ma5 a(Object obj, yra yraVar, bzc bzcVar) {
        byte b = 0;
        byte b2 = 1;
        byte b3 = 2;
        switch (this.a) {
            case 0:
                ksi ksiVar = (ksi) obj;
                Bitmap.Config[] configArr = ewi.a;
                if (e77.i(ksiVar.c, "file") && e77.i(ql2.M0(ul8.C(ksiVar)), "android_asset")) {
                    return new kh0(ksiVar, yraVar, b);
                }
                return null;
            case 1:
                return new si1((Bitmap) obj);
            case 2:
                return new as1((byte[]) obj, yraVar, b);
            case 3:
                return new as1((ByteBuffer) obj, yraVar, b2);
            case 4:
                ksi ksiVar2 = (ksi) obj;
                if (e77.i(ksiVar2.c, "content")) {
                    return new q93(ksiVar2, yraVar);
                }
                return null;
            case 5:
                ksi ksiVar3 = (ksi) obj;
                if (e77.i(ksiVar3.c, "data")) {
                    return new kh0(ksiVar3, yraVar, b2);
                }
                return null;
            case 6:
                return new as1((Drawable) obj, yraVar, b3);
            case 7:
                ksi ksiVar4 = (ksi) obj;
                String str = ksiVar4.c;
                if ((str != null && !str.equals("file")) || ksiVar4.e == null) {
                    return null;
                }
                Bitmap.Config[] configArr2 = ewi.a;
                if (e77.i(ksiVar4.c, "file") && e77.i(ql2.M0(ul8.C(ksiVar4)), "android_asset")) {
                    return null;
                }
                return new kh0(ksiVar4, yraVar, b3);
            case 8:
                ksi ksiVar5 = (ksi) obj;
                if (e77.i(ksiVar5.c, "jar:file")) {
                    return new kh0(ksiVar5, yraVar, (byte) 3);
                }
                return null;
            default:
                ksi ksiVar6 = (ksi) obj;
                if (e77.i(ksiVar6.c, "android.resource")) {
                    return new kh0(ksiVar6, yraVar, (byte) 4);
                }
                return null;
        }
    }
}
