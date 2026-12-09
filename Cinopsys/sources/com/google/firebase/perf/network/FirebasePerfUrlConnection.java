package com.google.firebase.perf.network;

import defpackage.c47;
import defpackage.d47;
import defpackage.kaa;
import defpackage.laa;
import defpackage.qbh;
import defpackage.qhi;
import defpackage.vmb;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfUrlConnection {
    public static Object getContent(URL url) throws IOException {
        vmb vmbVar = new vmb((Object) url, (byte) 12);
        qhi qhiVar = qhi.K;
        qbh qbhVar = new qbh();
        qbhVar.d();
        long j = qbhVar.q;
        kaa kaaVar = new kaa(qhiVar);
        try {
            URLConnection uRLConnectionP = vmbVar.p();
            if (uRLConnectionP instanceof HttpsURLConnection) {
                return new d47((HttpsURLConnection) uRLConnectionP, qbhVar, kaaVar).a.b();
            }
            return uRLConnectionP instanceof HttpURLConnection ? new c47((HttpURLConnection) uRLConnectionP, qbhVar, kaaVar).getContent() : uRLConnectionP.getContent();
        } catch (IOException e) {
            kaaVar.f(j);
            kaaVar.i(qbhVar.b());
            kaaVar.j(vmbVar.toString());
            laa.a(kaaVar);
            throw e;
        }
    }

    public static Object instrument(Object obj) throws IOException {
        if (obj instanceof HttpsURLConnection) {
            return new d47((HttpsURLConnection) obj, new qbh(), new kaa(qhi.K));
        }
        return obj instanceof HttpURLConnection ? new c47((HttpURLConnection) obj, new qbh(), new kaa(qhi.K)) : obj;
    }

    public static InputStream openStream(URL url) throws IOException {
        vmb vmbVar = new vmb((Object) url, (byte) 12);
        qhi qhiVar = qhi.K;
        qbh qbhVar = new qbh();
        if (!qhiVar.u.get()) {
            return vmbVar.p().getInputStream();
        }
        qbhVar.d();
        long j = qbhVar.q;
        kaa kaaVar = new kaa(qhiVar);
        try {
            URLConnection uRLConnectionP = vmbVar.p();
            if (uRLConnectionP instanceof HttpsURLConnection) {
                return new d47((HttpsURLConnection) uRLConnectionP, qbhVar, kaaVar).a.e();
            }
            return uRLConnectionP instanceof HttpURLConnection ? new c47((HttpURLConnection) uRLConnectionP, qbhVar, kaaVar).getInputStream() : uRLConnectionP.getInputStream();
        } catch (IOException e) {
            kaaVar.f(j);
            kaaVar.i(qbhVar.b());
            kaaVar.j(vmbVar.toString());
            laa.a(kaaVar);
            throw e;
        }
    }

    public static Object getContent(URL url, Class[] clsArr) throws IOException {
        vmb vmbVar = new vmb((Object) url, (byte) 12);
        qhi qhiVar = qhi.K;
        qbh qbhVar = new qbh();
        qbhVar.d();
        long j = qbhVar.q;
        kaa kaaVar = new kaa(qhiVar);
        try {
            URLConnection uRLConnectionP = vmbVar.p();
            if (uRLConnectionP instanceof HttpsURLConnection) {
                return new d47((HttpsURLConnection) uRLConnectionP, qbhVar, kaaVar).a.c(clsArr);
            }
            if (uRLConnectionP instanceof HttpURLConnection) {
                return new c47((HttpURLConnection) uRLConnectionP, qbhVar, kaaVar).getContent(clsArr);
            }
            return uRLConnectionP.getContent(clsArr);
        } catch (IOException e) {
            kaaVar.f(j);
            kaaVar.i(qbhVar.b());
            kaaVar.j(vmbVar.toString());
            laa.a(kaaVar);
            throw e;
        }
    }
}
