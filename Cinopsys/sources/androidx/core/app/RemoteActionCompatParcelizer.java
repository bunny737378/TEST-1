package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.ayi;
import defpackage.byi;
import defpackage.cyi;

/* JADX INFO: loaded from: classes2.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(ayi ayiVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        cyi cyiVarG = remoteActionCompat.a;
        boolean z = true;
        if (ayiVar.e(1)) {
            cyiVarG = ayiVar.g();
        }
        remoteActionCompat.a = (IconCompat) cyiVarG;
        CharSequence charSequence = remoteActionCompat.b;
        if (ayiVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((byi) ayiVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (ayiVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((byi) ayiVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) ayiVar.f(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (ayiVar.e(5)) {
            z2 = ((byi) ayiVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!ayiVar.e(6)) {
            z = z3;
        } else if (((byi) ayiVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, ayi ayiVar) {
        ayiVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        ayiVar.h(1);
        ayiVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        ayiVar.h(2);
        Parcel parcel = ((byi) ayiVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        ayiVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        ayiVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        ayiVar.h(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        ayiVar.h(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
