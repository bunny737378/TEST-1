package defpackage;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xw implements Comparator {
    public final /* synthetic */ byte q;

    public /* synthetic */ xw(byte b) {
        this.q = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.q) {
            case 0:
                return e77.s(((nrb) obj2).a(), ((nrb) obj).a());
            case 1:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 2:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 3:
                String name = ((File) obj).getName();
                byte b = cg3.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 4:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b2 = bArr[i];
                    byte b3 = bArr2[i];
                    if (b2 != b3) {
                        return b2 - b3;
                    }
                }
                return 0;
            case 5:
                return e77.s(((t87) obj).b, ((t87) obj2).b);
            case 6:
                u47 u47Var = (u47) obj;
                u47 u47Var2 = (u47) obj2;
                return (u47Var.t - u47Var.q) - (u47Var2.t - u47Var2.q);
            case 7:
                ci7 ci7Var = (ci7) obj;
                ci7 ci7Var2 = (ci7) obj2;
                float f = ci7Var.Z.p.X;
                float f2 = ci7Var2.Z.p.X;
                return f == f2 ? e77.s(ci7Var.w(), ci7Var2.w()) : Float.compare(f, f2);
            case 8:
                return e77.s(((pm7) obj).getIndex(), ((pm7) obj2).getIndex());
            default:
                return ((vo0) ((we3) obj)).a.compareTo(((vo0) ((we3) obj2)).a);
        }
    }
}
