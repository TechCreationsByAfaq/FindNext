
internal suspend fun removeMember(db: FirebaseFirestore, circle: String, uid: String) {
    val doc = db.collection("findnextCircles").document(circle)
    db.batch()
        .delete(db.collection("findnextMemberships").document(uid))
        .delete(doc.collection("members").document(uid))
        .delete(doc.collection("locations").document(uid))
        .delete(doc.collection("signals").document(uid))
        .set(doc.collection("removed").document(uid), mapOf("at" to com.google.firebase.firestore.FieldValue.serverTimestamp()))
        .commit().await()
}
