package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.io.FileNotFoundException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class q93 implements ma5 {
    public final ksi a;
    public final yra b;

    public q93(ksi ksiVar, yra yraVar) {
        this.a = ksiVar;
        this.b = yraVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    @Override // defpackage.ma5
    public final Object a(zq4 zq4Var) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        List listC;
        int size;
        Bundle bundle;
        ksi ksiVar = this.a;
        Uri uri = Uri.parse(ksiVar.a);
        yra yraVar = this.b;
        ContentResolver contentResolver = yraVar.a.getContentResolver();
        String str = ksiVar.d;
        if (e77.i(str, "com.android.contacts") && e77.i(ql2.T0(ul8.C(ksiVar)), "display_photo")) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                fn2.e(uri, "'.", "Unable to find a contact photo associated with '");
                return null;
            }
        } else if (Build.VERSION.SDK_INT >= 29 && e77.i(str, "media") && (size = (listC = ul8.C(ksiVar)).size()) >= 3 && e77.i(listC.get(size - 3), "audio") && e77.i(listC.get(size - 2), "albums")) {
            wsf wsfVar = yraVar.b;
            s74 s74Var = wsfVar.a;
            j74 j74Var = s74Var instanceof j74 ? (j74) s74Var : null;
            if (j74Var != null) {
                int i = j74Var.a;
                s74 s74Var2 = wsfVar.b;
                j74 j74Var2 = s74Var2 instanceof j74 ? (j74) s74Var2 : null;
                if (j74Var2 != null) {
                    int i2 = j74Var2.a;
                    bundle = new Bundle(1);
                    bundle.putParcelable("android.content.extra.SIZE", new Point(i, i2));
                } else {
                    bundle = null;
                }
            } else {
                bundle = null;
            }
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                fn2.e(uri, "'.", "Unable to find a music thumbnail associated with '");
                return null;
            }
        } else {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                fn2.e(uri, "'.", "Unable to open '");
                return null;
            }
        }
        return new o1g(new s1g(new qyc(s06.r0(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), yraVar.e, new n73(assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uri), bo3.u);
    }
}
