package com.joelkojma.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.joelkojma.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ArtworkGallery(
                        modifier = Modifier.fillMaxSize()
                            .background(MaterialTheme.colorScheme.secondary)
                    )
                }
            }
        }
    }
}

data class ArtworkData(
    @DrawableRes val image: Int,
    @StringRes val title: Int,
    @StringRes val artist: Int
)

@Composable
fun ArtworkGallery(
    modifier: Modifier = Modifier
) {
    val artworks = listOf(
        ArtworkData(R.drawable.joel_and_sea, R.string.artwork_1_title, R.string.artwork_1_artist),
        ArtworkData(R.drawable.sunset_albania, R.string.artwork_2_title, R.string.artwork_2_artist),
        ArtworkData(R.drawable.beautiful_beach, R.string.artwork_3_title, R.string.artwork_3_artist),
        ArtworkData(R.drawable.sunset_baltic_sea, R.string.artwork_4_title, R.string.artwork_4_artist)
    )

    var currentArtworkIndex by remember { mutableIntStateOf(0) }

    // You can now iterate over the 'artworks' list to display them.
    // For example, to display the first artwork:
    // if (artworks.isNotEmpty()) {
    //     Artwork(artworks[0].image)
    //     ArtworkDescription(title = artworks[0].title, artist = artworks[0].artist)
    // }

    Column (
        modifier = modifier
    ) {
        Artwork(artworks[currentArtworkIndex].image,
            modifier = Modifier.fillMaxSize()
                .padding(
                    16.dp
                )
                .weight(86f)
        )
        NavigationAndDescription(
            title = artworks[currentArtworkIndex].title,
            artist = artworks[currentArtworkIndex].artist,
            previous = { currentArtworkIndex = (currentArtworkIndex - 1 + artworks.size) % artworks.size },
            next = { currentArtworkIndex = (currentArtworkIndex + 1) % artworks.size },
            modifier = Modifier.fillMaxWidth().weight(12f).padding(top = 16.dp)
                .background(MaterialTheme.colorScheme.background)
        )
    }
}

@Composable
fun Artwork(
    @DrawableRes image: Int,
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(image),
        contentDescription = null,
        modifier = modifier
    )
}

@Composable
fun NavigationAndDescription(
    @StringRes title: Int, // Changed to @StringRes Int
    @StringRes artist: Int,
    next: () -> Unit,
    previous: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row (
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Button(
            onClick = previous,
            modifier = Modifier.size(64.dp),
            shape = CircleShape,
            contentPadding = PaddingValues(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = Color.Black
            )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "previous",
                modifier = Modifier.size(64.dp)
            )
        }
        ArtworkDescription(
            title = title,
            artist = artist,
            modifier = Modifier
        )
        Button(
            onClick = next,
            modifier = Modifier.size(64.dp),
            shape = CircleShape,
            contentPadding = PaddingValues(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = Color.Black
            )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "next",
                modifier = Modifier.size(64.dp),
            )
        }
    }

}

@Composable
fun ArtworkDescription(
    @StringRes title: Int, // Changed to @StringRes Int
    @StringRes artist: Int, // Changed to @StringRes Int
    modifier: Modifier = Modifier
) {
    Column (
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Text(
            text = stringResource(title), // Changed to stringResource(title)
            modifier = Modifier,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = stringResource(artist), // Changed to stringResource(artist)
        )
    }
}

@Preview(showBackground = true,
    showSystemUi = true)
@Composable
fun GreetingPreview() {
    ArtSpaceTheme {
        ArtworkGallery(
            modifier = Modifier.fillMaxSize()
                .background(MaterialTheme.colorScheme.secondary)
        )
    }
}
