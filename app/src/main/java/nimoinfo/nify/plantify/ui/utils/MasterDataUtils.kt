package nimoinfo.nify.plantify.ui.utils

import android.content.Context
import nimoinfo.nify.plantify.ui.data.CommonDataClass



object MasterDataUtils {
    var getCommonList = ArrayList<CommonDataClass>()
    fun Contextlist(Context: Context): ArrayList<CommonDataClass> {
        val itemList = ArrayList<CommonDataClass>()
        itemList.add(
            CommonDataClass(
                "https://media.istockphoto.com/id/1181366400/photo/in-the-hands-of-trees-growing-seedlings-bokeh-green-background-female-hand-holding-tree-on.jpg?s=612x612&w=0&k=20&c=jWUMrHgjMY9zQXsAwZFb1jfM6KxZE16-IXI1bvehjQM=",
                "Cactus",
                "Cactus",
                "$10"
            )
        )

        itemList.add(
            CommonDataClass(
                "https://www.freepik.com/premium-vector/dieffenbachia-home-plant-isolated-flat-vector-illustration-white-background_348245002.htm",
                "African iris",
                "African Iris",
                "$5"
            )
        )
        itemList.add(
            CommonDataClass(
                "https://watchandlearn.scholastic.com/content/dam/classroom-magazines/watchandlearn/videos/animals-and-plants/plants/what-are-plants-/What-Are-Plants.jpg",
                "Dahlia",
                "Dahlia",
                "$15"
            )
        )

        itemList.add(
            CommonDataClass(
                "https://www.thespruce.com/grow-great-garlic-3016629",
                "Garlic",
                "Garlic",
                "$3"
            )
        )

        itemList.add(
            CommonDataClass(
                "https://www.thespruce.com/purple-ice-plant-2132553",
                "Ice Plant",
                "Ice Plant",
                "$12"
            )
        )
        return itemList
    }

    fun viewPagerImage() : ArrayList<String> {

        val itemList = ArrayList<String>()

        itemList.add("https://media.istockphoto.com/id/1181366400/photo/in-the-hands-of-trees-growing-seedlings-bokeh-green-background-female-hand-holding-tree-on.jpg?s=612x612&w=0&k=20&c=jWUMrHgjMY9zQXsAwZFb1jfM6KxZE16-IXI1bvehjQM=")
        itemList.add("https://www.pngall.com/wp-content/uploads/2016/07/Plants-Free-Download-PNG.png")
        itemList.add("https://www.thespruce.com/grow-great-garlic-3016629")
        itemList.add("https://www.thespruce.com/purple-ice-plant-2132553")
        itemList.add("https://watchandlearn.scholastic.com/content/dam/classroom-magazines/watchandlearn/videos/animals-and-plants/plants/what-are-plants-/What-Are-Plants.jpg")
        return itemList
    }
}